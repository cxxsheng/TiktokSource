package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.search.impl.search.model.LiveSearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0BBD, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BBD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0BBC a;

    public C0BBD(C0BBC c0bbc) {
        this.a = c0bbc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        EditText editText = this.a.f;
        if (editText != null) {
            editText.setCursorVisible(true);
        }
        EditText editText2 = this.a.f;
        if (editText2 != null) {
            editText2.setHint(C0BBC.y);
        }
        View view = this.a.g;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.a.h;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        EditText editText3 = this.a.f;
        if (editText3 != null) {
            editText3.requestFocus();
        }
        final C0BBC c0bbc = this.a;
        Bundle arguments = c0bbc.getArguments();
        if (arguments != null && (string = arguments.getString("default_search_key", null)) != null && (!TextUtils.isEmpty(string))) {
            C0BBF.LIZ = string;
        } else {
            if (C0BBF.LJ != 1) {
                c0bbc.xV();
                GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0BB8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C293600BVz.LIZIZ(c0bbc.f);
                    }
                }, 50L);
            }
            c0bbc.s = null;
        }
        EditText editText4 = c0bbc.f;
        if (editText4 != null) {
            editText4.setText(C0BBF.LIZ);
        }
        C0BBF.LIZIZ = 0L;
        LiveSearchResultParam liveSearchResultParam = new LiveSearchResultParam();
        liveSearchResultParam.setKeyword(C0BBF.LIZ);
        c0bbc.wV(liveSearchResultParam, true);
        c0bbc.s = null;
    }
}
