package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.bridge.api.annotation.AdBridge;
import kotlin.jvm.internal.Intrinsics;

@AdBridge(desc = "展示带图片的Toast", group = {66049}, name = "showImageToast", owner = "cenmingdi")
/* renamed from: X.0qPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553370qPs extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1553370qPs(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showImageToast";
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r10, X.InterfaceC537170KvI r11) {
        /*
            r9 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.content.Context r7 = r9.getContext()
            r4 = 0
            if (r7 != 0) goto L17
            java.lang.String r0 = "context is null"
            r11.onFailed(r4, r0)
            return
        L17:
            java.lang.String r0 = "type"
            int r8 = r10.optInt(r0)
            java.lang.String r0 = "message"
            java.lang.String r6 = r10.optString(r0)
            android.widget.Toast r5 = new android.widget.Toast
            r5.<init>(r7)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r7)
            r0 = 2131565854(0x7f0d1d1e, float:1.8757233E38)
            r3 = 0
            android.view.View r2 = r1.inflate(r0, r3)
            r0 = 2131406410(0x7f0aae4a, float:1.8433842E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            r0 = 2131255005(0x7f085edd, float:1.8126757E38)
            r1.setBackgroundResource(r0)
            r0 = 2131406443(0x7f0aae6b, float:1.843391E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setText(r6)
            r1 = 2131406417(0x7f0aae51, float:1.8433857E38)
            r6 = 2
            if (r8 == 0) goto L94
            r0 = 1
            if (r8 == r0) goto L87
            if (r8 == r6) goto L94
        L58:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.bridge.api.AdBridgeServiceProvider.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0qO3 r0 = (X.InterfaceC1552240qO3) r0
            if (r0 == 0) goto L85
            X.0qPu r0 = r0.getDepend()
            if (r0 == 0) goto L85
            int r1 = r0.LIZ(r7)
        L6c:
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getStatusBarHeight()
            int r0 = r0 + r1
            int r1 = -r0
            int r1 = r1 / r6
            r0 = 17
            r5.setGravity(r0, r4, r1)
            r5.setView(r2)
            r5.setDuration(r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r5)
            r11.onSuccess(r3)
            return
        L85:
            r1 = 0
            goto L6c
        L87:
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 2131243382(0x7f083176, float:1.8103182E38)
            r1.setImageResource(r0)
            goto L58
        L94:
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 2131243384(0x7f083178, float:1.8103186E38)
            r1.setImageResource(r0)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1553370qPs.handle(org.json.JSONObject, X.0KvI):void");
    }
}
