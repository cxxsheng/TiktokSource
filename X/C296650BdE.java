package X;

import Y.ACListenerS43S0100000_6;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0BdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C296650BdE extends AbstractC296620BdB<RoomDecoration> {
    public final ImageView a;
    public final View.OnClickListener b;

    @Override // X.AbstractC296620BdB
    public final void h2(RoomDecoration roomDecoration) {
        boolean z;
        float f;
        RoomDecoration roomDecoration2 = roomDecoration;
        if (roomDecoration2 != null) {
            this.itemView.setTag(roomDecoration2);
            if (roomDecoration2.getImage() != null && roomDecoration2.getImage().getUrls() != null && roomDecoration2.getImage().getUrls().size() > 0) {
                ((C1486070ofK) TTLiveSDKContext.getHostService()).LJ().LJJLIIIJL(roomDecoration2.getImage(), new InterfaceC915670ZpK() { // from class: X.0BdG
                    @Override // X.InterfaceC915670ZpK
                    public final void LIZ(Bitmap bitmap) {
                        if (bitmap == null) {
                            return;
                        }
                        this.LIZ.a.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                        C296650BdE c296650BdE = this.LIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c296650BdE.itemView, c296650BdE.b);
                        this.LIZ.itemView.setTag(R.id._0_n_res_0x7f0ab13b, Integer.valueOf(bitmap.getHeight()));
                    }
                });
            }
            if (roomDecoration2.getId() == AnchorStickerWrapperWidget.E) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = this.a;
            if (z) {
                f = 0.3f;
            } else {
                f = 1.0f;
            }
            imageView.setAlpha(f);
        }
    }

    public C296650BdE(View view, ACListenerS43S0100000_6 aCListenerS43S0100000_6) {
        super(view);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fs3);
        this.b = aCListenerS43S0100000_6;
    }
}
