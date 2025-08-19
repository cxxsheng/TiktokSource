package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.rips.RipsDslKt;

/* renamed from: X.0uUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710270uUw {
    public static final PanelApi LIZ(Context context) {
        if (!(context instanceof FragmentActivity) || context == null) {
            return null;
        }
        return (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, RipsScene.ChatRoom);
    }

    public static final RefMsgApi LIZIZ(Context context) {
        if (!(context instanceof FragmentActivity) || context == null) {
            return null;
        }
        return (RefMsgApi) RipsDslKt.getRipsService(context, RefMsgApi.class, RipsScene.ChatRoom);
    }
}
