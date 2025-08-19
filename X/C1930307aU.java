package X;

import Y.ACListenerS41S0100000_3;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.07aU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1930307aU extends AbstractC1930107aS<RoomDecoration> {
    public final ImageView a;
    public final View.OnClickListener b;

    @Override // X.AbstractC1930107aS
    public final void h2(RoomDecoration roomDecoration) {
        boolean z;
        RoomDecoration roomDecoration2 = roomDecoration;
        if (roomDecoration2 != null) {
            this.itemView.setTag(roomDecoration2);
            if (roomDecoration2.getImage() != null && roomDecoration2.getImage().getUrls() != null && roomDecoration2.getImage().getUrls().size() > 0) {
                ((C1486070ofK) TTLiveSDKContext.getHostService()).LJ().LJJLIIIJL(roomDecoration2.getImage(), new InterfaceC915670ZpK() { // from class: X.07aW
                    @Override // X.InterfaceC915670ZpK
                    public final void LIZ(Bitmap bitmap) {
                        if (bitmap == null) {
                            return;
                        }
                        this.LIZ.a.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                        C1930307aU c1930307aU = this.LIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1930307aU.itemView, c1930307aU.b);
                    }
                });
            }
            int i = 0;
            if (roomDecoration2.getId() == AnchorStickerWrapperWidget.E) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = this.a;
            if (z) {
                i = R.drawable.__res_0x7f08652a;
            }
            imageView.setBackgroundResource(i);
        }
    }

    public C1930307aU(View view, ACListenerS41S0100000_3 aCListenerS41S0100000_3) {
        super(view);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fs3);
        this.b = aCListenerS41S0100000_3;
    }
}
