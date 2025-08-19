package X;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper;
import com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS428S0000000_15;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617680s5b extends BaseQrCodeShareHelper implements ILiveQrCodeShareHelper {
    public static C1617680s5b LJIIL;
    public long LJII = -1;
    public boolean LJIIIIZZ;
    public ImageModel LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper, X.InterfaceC1618870s7W
    public final int LJIIIZ() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final float LJIILL() {
        return 280.0f;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d3f39;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3f39;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final String LJIJI() {
        return "MatchRoomQrCodeShareHelper";
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final String getRelatedReviewContent() {
        return "";
    }

    public C1617680s5b() {
        new ArrayList();
        this.LJIIJ = "";
        this.LJIIJJI = "";
        List<C1617730s5g> list = CollectionsKt__CollectionsKt.mutableListOf(new C1617730s5g(new ALambdaS916S0100000_32(this, 183)), new C1617730s5g(new ALambdaS916S0100000_32(this, 184)));
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZJ = list;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final void LJJ() {
        ImageModel imageModel;
        ArrayList arrayList = new ArrayList();
        if (this.LJIIIIZZ && (imageModel = this.LJIIIZ) != null) {
            arrayList.add(new C1617750s5i(imageModel, AFLambdaS428S0000000_15.get$arr$(3)));
        }
        this.LIZIZ = arrayList;
        super.LJJ();
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void setSavePicBitmap(Bitmap bitmap) {
        ILiveQrCodeShareHelper.DefaultImpls.setSavePicBitmap(this, bitmap);
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LIZ(String matchSchedule) {
        Intrinsics.checkNotNullParameter(matchSchedule, "matchSchedule");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LIZLLL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final Object LJFF(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJI(ImageModel raceLogo) {
        Intrinsics.checkNotNullParameter(raceLogo, "raceLogo");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJII(ImageModel imageModel) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJIIIIZZ(String matchTiming) {
        Intrinsics.checkNotNullParameter(matchTiming, "matchTiming");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final void LJIIJJI(View view, Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ujw);
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        ALogger.i("MatchRoomQrCodeShareHelper", "addOriginalPicToView is called");
    }
}
