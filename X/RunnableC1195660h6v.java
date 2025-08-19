package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.vision.result.lynx.LynxPhotoSearchResultFragmentWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0h6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1195660h6v implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1195680h6x a;

    public RunnableC1195660h6v(C1195680h6x c1195680h6x) {
        this.a = c1195680h6x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iIntValue;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        ContextWrapper contextWrapper;
        C1195680h6x c1195680h6x = this.a;
        c1195680h6x.d = true;
        LynxPhotoSearchResultFragmentWrapper lynxPhotoSearchResultFragmentWrapper = c1195680h6x.a;
        Bundle bundle = new Bundle();
        Integer num = this.a.b;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        bundle.putInt("detection_idx", iIntValue);
        lynxPhotoSearchResultFragmentWrapper.setArguments(bundle);
        C1195680h6x c1195680h6x2 = this.a;
        String str = c1195680h6x2.e;
        if (str != null) {
            Context context = c1195680h6x2.getContext();
            Context baseContext = null;
            if ((context instanceof LynxContext) && (contextWrapper = (ContextWrapper) context) != null) {
                baseContext = contextWrapper.getBaseContext();
            }
            if ((baseContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) baseContext) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str)) != null && (childFragmentManager = fragmentFindFragmentByTag.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(R.id.tar, c1195680h6x2.a, "lynx_photo_search_result");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }
}
