package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ab8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractViewOnClickListenerC945310ab8 extends C2ItemViewHolder implements C1B93, View.OnClickListener {
    public final C0M4N h;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    public abstract SmartImageView getCoverView();

    public abstract DuxTextView k2();

    public abstract SmartImageView l2();

    public abstract DuxImageView m2();

    public abstract DuxTextView o2();

    @Override // X.C1B93
    public final View LJIJJLI() {
        return C945360abD.LIZ(this);
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        if (getAdapterPosition() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        InterfaceC945320ab9 interfaceC945320ab9;
        String strLJIIL;
        C2Model mCurrentData = getMCurrentData();
        if (!(mCurrentData instanceof InterfaceC945330abA) || (interfaceC945320ab9 = (InterfaceC945320ab9) mCurrentData) == null || (strLJIIL = interfaceC945320ab9.LJIIL()) == null) {
            return "";
        }
        return strLJIIL;
    }

    public final void p2() {
        DuxImageView duxImageViewM2;
        DuxImageView duxImageViewM22 = m2();
        if ((duxImageViewM22 != null && duxImageViewM22.getVisibility() == 8) || (duxImageViewM2 = m2()) == null) {
            return;
        }
        duxImageViewM2.setVisibility(8);
    }

    public final void q2() {
        SmartImageView coverView;
        SmartImageView coverView2 = getCoverView();
        if ((coverView2 != null && coverView2.getVisibility() == 0) || (coverView = getCoverView()) == null) {
            return;
        }
        coverView.setVisibility(0);
    }

    public final void r2() {
        DuxImageView duxImageViewM2;
        DuxImageView duxImageViewM22 = m2();
        if ((duxImageViewM22 == null || duxImageViewM22.getVisibility() != 0) && (duxImageViewM2 = m2()) != null) {
            duxImageViewM2.setVisibility(0);
        }
        s2();
    }

    public final void s2() {
        DuxImageView duxImageViewM2 = m2();
        if (duxImageViewM2 != null) {
            boolean z = C1686790tt4.LIZ;
            if (C1686790tt4.LIZ) {
                duxImageViewM2.setImageResource(R.drawable.__res_0x7f082edb);
            } else {
                duxImageViewM2.setImageResource(R.drawable.__res_0x7f082ee5);
            }
            duxImageViewM2.setImageTintList(ContextCompat.getColorStateList(this.itemView.getContext(), R.color.ConstTextInverse));
        }
    }

    public void onClick(View view) {
        InterfaceC942300aWH interfaceC942300aWH;
        Aweme aweme;
        C0M4N c0m4n;
        ViewEventTracker.onViewClick(view);
        C2Model mCurrentData = getMCurrentData();
        if ((mCurrentData instanceof InterfaceC942300aWH) && (interfaceC942300aWH = (InterfaceC942300aWH) mCurrentData) != null && (aweme = interfaceC942300aWH.getAweme()) != null && (c0m4n = this.h) != null) {
            Integer numValueOf = Integer.valueOf(getAdapterPosition());
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c0m4n.Ej0(new C1688600tvz(aweme, numValueOf, context, null, getCoverView(), false, null, 208), false);
        }
    }

    public void j2(InterfaceC945330abA model) {
        boolean z;
        String str;
        String str2;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str3;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, this);
        Aweme aweme = model.getAweme();
        if (!C942350aWM.LJI(aweme) && !C942350aWM.LJFF(aweme) && !C942350aWM.LIZLLL(aweme)) {
            z = false;
        } else {
            z = true;
        }
        Pair[] pairArr = new Pair[3];
        String str4 = "";
        if (aweme == null || (lVideoBriefStruct2 = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct2.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("album_id", str);
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (str3 = episodeInfoStructNew.episodeId) != null) {
            str4 = str3;
        }
        pairArr[1] = TuplesKt.to("episode_id", str4);
        if (z) {
            str2 = "live_large_card";
        } else {
            str2 = "large_card";
        }
        pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        SmartImageView coverView = getCoverView();
        if (coverView != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(model.LJI());
            lightenImageRequestBuilderLoad.into(coverView);
            C1B6F.LIZ(lightenImageRequestBuilderLoad, coverView, this.itemView, mapMapOf, aweme, null, AFLambdaS319S0000000_21.get$arr$(390), null, null, null, null);
        }
        SmartImageView smartImageViewL2 = l2();
        if (smartImageViewL2 != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(model.LJIIIIZZ());
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.roundAsCircle(true);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageViewL2.getContext(), R.color.__res_0x7f0600f2);
            float fApplyDimension = TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            builderNewBuilder.LIZIZ = fApplyDimension;
            lightenImageRequestBuilderLoad2.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad2.LJIIZILJ = ContextCompat.getDrawable(smartImageViewL2.getContext(), R.drawable.__res_0x7f080a52);
            lightenImageRequestBuilderLoad2.resize(smartImageViewL2.getWidth(), smartImageViewL2.getHeight());
            lightenImageRequestBuilderLoad2.into(smartImageViewL2);
            lightenImageRequestBuilderLoad2.display();
        }
        DuxTextView duxTextViewO2 = o2();
        if (duxTextViewO2 != null) {
            if (PageLayoutSetting.LIZ()) {
                duxTextViewO2.setMaxLines(2);
            } else {
                duxTextViewO2.setMaxLines(1);
            }
            duxTextViewO2.setText(model.LIZJ());
        }
        DuxTextView duxTextViewK2 = k2();
        if (duxTextViewK2 != null) {
            duxTextViewK2.setText(model.LJIIJJI());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractViewOnClickListenerC945310ab8(View itemView, IC2DisplayListener displayListener, C0M4N c0m4n) {
        super(itemView, displayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        this.h = c0m4n;
    }
}
