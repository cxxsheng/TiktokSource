package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.gift.platform.business.anchor.AnchorGiftPanelSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0sri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647510sri implements InterfaceC1610706Cg, C07VH {
    public C17MJ a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        C17MJ c17mj = this.a;
        if (c17mj != null) {
            c17mj.dispose();
        }
        this.a = null;
    }

    public final void LIZ(Context context, AnchorGiftPanelSource showFrom, Function0<Unit> onSucceed, Function0<Unit> onFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(showFrom, "showFrom");
        Intrinsics.checkNotNullParameter(onSucceed, "onSucceed");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        ReadOnlyProperty readOnlyProperty = C671520QFn.LIZJ;
        KProperty<?>[] kPropertyArr = C671520QFn.LIZ;
        if (StringsKt__StringsKt.isBlank((String) readOnlyProperty.getValue(null, kPropertyArr[1]))) {
            onFailed.invoke();
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse((String) readOnlyProperty.getValue(null, kPropertyArr[1])).buildUpon();
        builderBuildUpon.appendQueryParameter("show_from", showFrom.getValue());
        try {
            this.a = ((InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class)).W7(context, builderBuildUpon.build(), null);
            onSucceed.invoke();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.an.anc60", "opancgipan", "java/lang/NullPointerException", ProfileManager.VERSION);
            onFailed.invoke();
            C17MJ c17mj = this.a;
            if (c17mj != null) {
                c17mj.dispose();
            }
            this.a = null;
        }
    }
}
