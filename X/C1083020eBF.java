package X;

import Y.ACListenerS16S0400000_24;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083020eBF extends AbstractC1082970eBA {
    public final ImageView e;
    public boolean f;
    public final Rect g;

    @Override // X.AbstractC1082970eBA
    public final void h2() {
    }

    @Override // X.AbstractC1082970eBA
    public final void j2(boolean z) {
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setSelected(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1083020eBF(final View itemView, final InterfaceC1083010eBE interfaceC1083010eBE, final InterfaceC1083860eCb interfaceC1083860eCb) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = new Rect();
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ros);
        this.a.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS16S0400000_24(this, interfaceC1083010eBE, itemView, interfaceC1083860eCb, 17));
        this.a.setOnTargetViewClickListener(new InterfaceC1083040eBH(interfaceC1083010eBE, itemView, interfaceC1083860eCb) { // from class: X.0eBG
            public final /* synthetic */ View LIZ;

            {
                this.LIZ = itemView;
            }
        });
    }
}
