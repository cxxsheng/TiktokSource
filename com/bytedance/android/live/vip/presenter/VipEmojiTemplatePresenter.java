package com.bytedance.android.live.vip.presenter;

import X.C1115190f18;
import X.C1115200f19;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1649450suq;
import X.C17O1;
import X.C658270Pl8;
import X.InterfaceC1115010f0q;
import X.InterfaceC1430390nDW;
import X.InterfaceC1486810ogW;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.api.ProfitApi;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VipEmojiTemplatePresenter {
    public final InterfaceC1115010f0q LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Context LIZLLL;
    public final String LJ;
    public Bitmap LJFF;
    public final CompositeDisposable LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public C1115200f19 LJIIJ;
    public C1115190f18 LJIIJJI;
    public final String LJIIL;
    public NLESegmentComposerFilter LJIILIIL;
    public NLEEditor LJIILJJIL;
    public NLEMediaSessionPublic LJIILL;

    public final void LIZLLL() {
        InterfaceC1115010f0q interfaceC1115010f0q = this.LIZ;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b7a3);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        interfaceC1115010f0q.showDownloadingDialog(strLJJIII);
        RxUtilKt.LIZIZ(Single.just(1).observeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 5), 0)), this.LJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        RxUtilKt.LIZIZ(((ProfitApi) ((InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class)).getService(ProfitApi.class)).getVipEmojiTemplateData().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 2), 0), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 3), 0)), this.LJI);
        File file = new File(((C17O1) C658270Pl8.LIZ(C17O1.class)).pM0(this.LIZLLL), (String) C1649450suq.LIZIZ.getValue(null, C1649450suq.LIZ[0]));
        if (file.exists()) {
            this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getPath());
            this.LIZ.onPortraitUpdate(new BitmapDrawable(C1621630sBy.LJIJI(), this.LJFF));
        }
    }

    public final void LIZJ(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS201S1100000_25(this, errorMsg, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.vip.presenter.VipEmojiTemplatePresenter.LIZ(java.lang.String):void");
    }

    public VipEmojiTemplatePresenter(InterfaceC1115010f0q view, String requestPage, String authorId, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = view;
        this.LIZIZ = requestPage;
        this.LIZJ = authorId;
        this.LIZLLL = context;
        this.LJ = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        this.LJI = new CompositeDisposable();
        this.LJIIL = "9587139";
    }
}
