package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.dux.widget.DuxCheckedTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.newfollow.ui.AutoWarpView;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateTagStruct;
import com.ss.android.ugc.aweme.poi.ui.comment.CommentGradeAutoWarpAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05L6, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05L6 {
    public final View LIZ;
    public final RemoteImageView LIZIZ;
    public final DuxCheckedTextView LIZJ;
    public PoiTagRateGradeStruct LIZLLL;
    public final /* synthetic */ CommentGradeAutoWarpAdapter LJ;

    public final void LIZ(boolean z) {
        UrlModel urlModel;
        C13428057f c13428057f;
        C13428057f c13428057f2;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout;
        PoiTagRateGradeStruct poiTagRateGradeStruct = this.LIZLLL;
        if (poiTagRateGradeStruct != null) {
            CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter = this.LJ;
            RemoteImageView remoteImageView = this.LIZIZ;
            if (z) {
                urlModel = poiTagRateGradeStruct.selectedUri;
            } else {
                urlModel = poiTagRateGradeStruct.unSelectUri;
            }
            FrescoHelper.LJIIJJI(urlModel, remoteImageView);
            this.LIZJ.setChecked(z);
            if (!commentGradeAutoWarpAdapter.LJII && (frameLayout = commentGradeAutoWarpAdapter.LJFF) != null) {
                frameLayout.setVisibility(8);
            }
            if (z) {
                commentGradeAutoWarpAdapter.LJ.setVisibility(0);
                List<PoiTagRateTagStruct> list = poiTagRateGradeStruct.rateTags;
                if (list != null) {
                    if (commentGradeAutoWarpAdapter.LIZJ == 0) {
                        CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter2 = this.LJ;
                        AutoWarpView autoWarpView = commentGradeAutoWarpAdapter2.LJ;
                        if (!commentGradeAutoWarpAdapter2.LJIILIIL) {
                            autoWarpView.setMaxLine(1);
                            C13429057g c13429057g = new C13429057g(list, DimensUtilKt.getDp(64));
                            commentGradeAutoWarpAdapter2.LJIIL = c13429057g;
                            autoWarpView.setAdapter(c13429057g);
                            if (list.isEmpty()) {
                                FrameLayout frameLayout2 = commentGradeAutoWarpAdapter2.LJFF;
                                if (frameLayout2 != null) {
                                    frameLayout2.setVisibility(8);
                                }
                            } else {
                                FrameLayout frameLayout3 = commentGradeAutoWarpAdapter2.LJFF;
                                if (frameLayout3 != null) {
                                    layoutParams = frameLayout3.getLayoutParams();
                                    if (layoutParams != null) {
                                        layoutParams.height = DimensUtilKt.getDp(36);
                                    }
                                } else {
                                    layoutParams = null;
                                }
                                FrameLayout frameLayout4 = commentGradeAutoWarpAdapter2.LJFF;
                                if (frameLayout4 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, layoutParams);
                                }
                                View viewInflate = LayoutInflater.from(this.LJ.LJ.getContext()).inflate(R.layout.__res_0x7f0d2920, (ViewGroup) null);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS16S0200000_2(this.LJ, list, 885));
                                Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
                                autoWarpView.addView(viewInflate);
                            }
                        } else {
                            autoWarpView.setMaxLine(2);
                            C13428057f c13428057f3 = new C13428057f(list);
                            commentGradeAutoWarpAdapter2.LJIIL = c13428057f3;
                            autoWarpView.setAdapter(c13428057f3);
                        }
                        Function0<Unit> function0 = commentGradeAutoWarpAdapter.LJIIIZ;
                        if (function0 != null && (c13428057f2 = commentGradeAutoWarpAdapter.LJIIL) != null) {
                            c13428057f2.LJ = function0;
                        }
                    } else {
                        C13428057f c13428057f4 = new C13428057f(list);
                        commentGradeAutoWarpAdapter.LJIIL = c13428057f4;
                        commentGradeAutoWarpAdapter.LJ.setAdapter(c13428057f4);
                        Function0<Unit> function02 = commentGradeAutoWarpAdapter.LJIIIZ;
                        if (function02 != null && (c13428057f = commentGradeAutoWarpAdapter.LJIIL) != null) {
                            c13428057f.LJ = function02;
                        }
                    }
                }
                commentGradeAutoWarpAdapter.LJIIJJI = poiTagRateGradeStruct.type;
            }
        }
    }

    public C05L6(CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter, View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.LJ = commentGradeAutoWarpAdapter;
        this.LIZ = root;
        this.LIZIZ = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.j74);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.j76);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (DuxCheckedTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
