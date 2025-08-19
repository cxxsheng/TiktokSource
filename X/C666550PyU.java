package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.empty.MultiLinkAudioCommonEmptyMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C666550PyU extends AbstractC663910PuE<C663070Pss> {
    public C663070Pss e;
    public C662760PsN f;
    public View g;
    public TextView h;
    public C666560PyV i;
    public PositionNameTv j;
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public C1HWJ f1987m;
    public Integer n;
    public CompositeDisposable o;

    public void LJJ() {
    }

    public int LJJI() {
        return R.drawable.__res_0x7f086c58;
    }

    public void LJJIII() {
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C663070Pss c663070Pss = this.e;
        if (c663070Pss != null) {
            return c663070Pss.LIZJ;
        }
        return null;
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void onDetach() {
        super.onDetach();
        CompositeDisposable compositeDisposable = this.o;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public C1HWJ LJJIFFI() {
        int i = C663800Pu3.LIZ[LJIIZILJ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return new C1HWK(LJIILLIIL());
        }
        return new C1HWM(LJIILLIIL());
    }

    public final void LJJIIZ() {
        int i;
        LinkmicPositionItem linkmicPositionItemLIZJ;
        int i2;
        List<Integer> listEmptyList;
        C663070Pss c663070Pss;
        PositionNameTv positionNameTv;
        C663070Pss c663070Pss2 = this.e;
        if (c663070Pss2 != null) {
            i = c663070Pss2.LIZLLL;
        } else {
            i = -1;
        }
        if (!C670250QAq.LJFF(i) && (positionNameTv = this.j) != null) {
            UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
        }
        PositionNameTv positionNameTv2 = this.j;
        if (positionNameTv2 != null) {
            C663070Pss c663070Pss3 = this.e;
            if (c663070Pss3 != null) {
                linkmicPositionItemLIZJ = c663070Pss3.LIZJ();
            } else {
                linkmicPositionItemLIZJ = null;
            }
            boolean zLIZLLL = C307660Buz.LIZLLL();
            C663070Pss c663070Pss4 = this.e;
            boolean z = false;
            if (c663070Pss4 != null) {
                i2 = c663070Pss4.LJFF;
                listEmptyList = c663070Pss4.LJI;
                if (listEmptyList == null) {
                }
                c663070Pss = this.e;
                if (c663070Pss != null && c663070Pss.LIZLLL > 0) {
                    z = true;
                }
                PositionNameTv.LJIJJLI(positionNameTv2, linkmicPositionItemLIZJ, zLIZLLL, i2, listEmptyList, z);
            }
            i2 = 0;
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            c663070Pss = this.e;
            if (c663070Pss != null) {
                z = true;
            }
            PositionNameTv.LJIJJLI(positionNameTv2, linkmicPositionItemLIZJ, zLIZLLL, i2, listEmptyList, z);
        }
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJJ();
        if (LJIIL() == 0) {
            if (LJIIZILJ() == MicSeatScene.AUDIO_LINK_HAMLET_AVATAR || LJIIZILJ() == MicSeatScene.AUDIO_LINK_STAGE_ENLARGE) {
                C666560PyV c666560PyV = this.i;
                if (c666560PyV != null) {
                    c666560PyV.LIZJ.setTextSize(2, 10.0f);
                }
                C666560PyV c666560PyV2 = this.i;
                if (c666560PyV2 != null) {
                    int iLIZJ = C1621630sBy.LIZJ(36.0f);
                    int iLIZJ2 = C1621630sBy.LIZJ(36.0f);
                    ViewGroup.LayoutParams layoutParams = c666560PyV2.LIZIZ.getLayoutParams();
                    layoutParams.width = iLIZJ;
                    layoutParams.height = iLIZJ2;
                }
            }
        }
    }

    public final void LJJII(boolean z) {
        C663070Pss c663070Pss;
        int i;
        C666560PyV c666560PyV;
        C663070Pss c663070Pss2 = this.e;
        if (c663070Pss2 != null && c663070Pss2.LIZLLL() && (c663070Pss = this.e) != null && c663070Pss.LJ()) {
            if (z && (c666560PyV = this.i) != null) {
                c666560PyV.LIZLLL(c666560PyV.LJII / 2);
            }
            C666560PyV c666560PyV2 = this.i;
            if (c666560PyV2 != null) {
                c666560PyV2.LJ(R.drawable.__res_0x7f086c57);
            }
            C663070Pss c663070Pss3 = this.e;
            if (c663070Pss3 != null && c663070Pss3.LJII()) {
                i = R.string.__res_0x7f11a41b;
            } else {
                i = R.string.__res_0x7f1199bd;
            }
            String strLJJIII = C1621630sBy.LJJIII(i);
            C666560PyV c666560PyV3 = this.i;
            if (c666560PyV3 != null) {
                c666560PyV3.LJII(strLJJIII);
            }
        }
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab152);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab153);
        this.j = (PositionNameTv) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1bo_res_0x7f0ab204);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_r_res_0x7f0ab18f);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.avatar);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_5_res_0x7f0ab14d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab154);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = new C666560PyV((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_7_res_0x7f0ab14f), LJJI(), this instanceof MultiLinkAudioCommonEmptyMicSeatBasicLayer);
        C1HWJ c1hwjLJJIFFI = LJJIFFI();
        this.f1987m = c1hwjLJJIFFI;
        if (c1hwjLJJIFFI != null) {
            c1hwjLJJIFFI.LIZIZ();
        }
        this.o = new CompositeDisposable();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C666550PyU(MicSeatScene scene, InterfaceC664060PuT interfaceC664060PuT) {
        super(scene, interfaceC664060PuT);
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJIIJ, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C663070Pss itemData, int i) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.e = itemData;
        this.n = Integer.valueOf(i);
        LJJIII();
        C666560PyV c666560PyV = this.i;
        if (c666560PyV != null) {
            c666560PyV.LIZ = this.e;
            c666560PyV.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJIIJZLJL, reason: merged with bridge method [inline-methods] */
    public void LJIIIZ(C663070Pss itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.e = itemData;
        this.n = Integer.valueOf(i);
    }
}
