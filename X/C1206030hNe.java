package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.gallery.SearchAiImageGalleryDialog;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.MMod;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206030hNe {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final Context LIZ;
    public final InterfaceC1206070hNi LIZIZ;
    public ConstraintLayout LIZJ;
    public SmartImageView LIZLLL;
    public View LJ;
    public C1206170hNs LJFF;
    public C850820XJd LJI;
    public final C1206060hNh LJII;

    public final void LIZJ(String str) {
        C1202560hI3 c1202560hI3Yk1;
        String enterFrom;
        String enterFromSecond;
        String str2;
        EnterMobParams enterMobParams;
        C1201570hGS c1201570hGSLJJIIJZLJL;
        EnterMobParams enterMobParams2;
        EnterMobParams enterMobParams3;
        C1200530hEm c1200530hEmLIZLLL;
        InterfaceC1206070hNi interfaceC1206070hNi = this.LIZIZ;
        String enterMethod = null;
        if (interfaceC1206070hNi != null && (c1200530hEmLIZLLL = interfaceC1206070hNi.LIZLLL()) != null) {
            c1202560hI3Yk1 = c1200530hEmLIZLLL.Yk1();
        } else {
            c1202560hI3Yk1 = null;
        }
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL(str);
        if (c1202560hI3Yk1 != null && (enterMobParams3 = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams3.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        if (c1202560hI3Yk1 != null && (enterMobParams2 = c1202560hI3Yk1.LIZ) != null) {
            enterFromSecond = enterMobParams2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchAiPageClickEvent.LJJJLL(enterFromSecond);
        searchAiPageClickEvent.LJLJLLL("ai_chat");
        InterfaceC1206070hNi interfaceC1206070hNi2 = this.LIZIZ;
        if (interfaceC1206070hNi2 != null && (c1201570hGSLJJIIJZLJL = interfaceC1206070hNi2.LJJIIJZLJL()) != null) {
            str2 = c1201570hGSLJJIIJZLJL.c;
        } else {
            str2 = null;
        }
        searchAiPageClickEvent.LJJZ(str2);
        if (c1202560hI3Yk1 != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            enterMethod = enterMobParams.getEnterMethod();
        }
        searchAiPageClickEvent.LJJJLZIJ(enterMethod);
        searchAiPageClickEvent.post();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hNh] */
    public C1206030hNe(Context context, InterfaceC1206070hNi interfaceC1206070hNi) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = interfaceC1206070hNi;
        this.LJII = new InterfaceC850850XJg() { // from class: X.0hNh
            /* JADX WARN: Removed duplicated region for block: B:50:0x0094 A[PHI: r7
              0x0094: PHI (r7v3 float) = (r7v0 float), (r7v4 float) binds: [B:39:0x007b, B:48:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:80:0x00e8 A[PHI: r7
              0x00e8: PHI (r7v1 float) = (r7v0 float), (r7v2 float) binds: [B:69:0x00cf, B:78:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC850850XJg
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r11, android.graphics.RectF r12) {
                /*
                    Method dump skipped, instructions count: 237
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1206060hNh.LIZ(int, android.graphics.RectF):void");
            }
        };
    }

    public final void LIZIZ(AiQueryBubbleInfo bubbleInfo, boolean z) {
        AiQueryBoundingBox boundingBox;
        ConstraintLayout constraintLayout;
        C850810XJc c850810XJc;
        Size size;
        C1206180hNt c1206180hNt;
        Intrinsics.checkNotNullParameter(bubbleInfo, "bubbleInfo");
        if (z && (boundingBox = bubbleInfo.getBoundingBox()) != null) {
            List<MMod> mmodList = boundingBox.getMmodList();
            boolean zLJIJJ = false;
            if (mmodList != null && !mmodList.isEmpty()) {
                boolean needRectAnimation = boundingBox.getNeedRectAnimation();
                if (needRectAnimation) {
                    boundingBox.setNeedRectAnimation(false);
                }
                if (this.LJI == null) {
                    this.LJI = new C850820XJd(this.LIZ, new C850830XJe(false, Float.valueOf(3.0f), Float.valueOf(2.0f), Float.valueOf(2.0f), Float.valueOf(1.5f), Float.valueOf(0.5f), Float.valueOf(12.0f), Float.valueOf(8.0f), Float.valueOf(28.0f), Float.valueOf(2.0f), Float.valueOf(6.0f), 1));
                }
                SmartImageView smartImageView = this.LIZLLL;
                if (smartImageView != null && (constraintLayout = this.LIZJ) != null) {
                    int selectedIndex = boundingBox.getSelectedIndex();
                    C850820XJd c850820XJd = this.LJI;
                    if (c850820XJd != null) {
                        C1206170hNs c1206170hNs = this.LJFF;
                        if (c1206170hNs == null || (c1206180hNt = c1206170hNs.LIZ) == null || (size = c1206180hNt.LIZIZ) == null) {
                            size = new Size(0, 0);
                        }
                        c850820XJd.LIZIZ(size, constraintLayout, smartImageView, boundingBox, R.id.abe, R.id.w27, Integer.valueOf(selectedIndex), needRectAnimation);
                    }
                    InterfaceC1206070hNi interfaceC1206070hNi = this.LIZIZ;
                    if (interfaceC1206070hNi != null) {
                        zLJIJJ = interfaceC1206070hNi.LJIJJ(true);
                    }
                    C850820XJd c850820XJd2 = this.LJI;
                    if (c850820XJd2 != null && (c850810XJc = c850820XJd2.LIZJ) != null) {
                        c850810XJc.setEnableSelectDetection(zLJIJJ);
                    }
                    C850820XJd c850820XJd3 = this.LJI;
                    if (c850820XJd3 != null) {
                        c850820XJd3.LIZ(this.LJII);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0hNf] */
    public final void LIZ(C2226908hE c2226908hE, final AiQueryBoundingBox boundingBox, Bitmap bitmap) {
        boolean zLJIJJ;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        InterfaceC1206070hNi interfaceC1206070hNi = this.LIZIZ;
        int selectedIndex = 0;
        if (interfaceC1206070hNi != null) {
            zLJIJJ = interfaceC1206070hNi.LJIJJ(true);
        } else {
            zLJIJJ = false;
        }
        C850820XJd c850820XJd = this.LJI;
        if (c850820XJd != null) {
            C850810XJc c850810XJc = c850820XJd.LIZJ;
            if (c850810XJc != null) {
                selectedIndex = c850810XJc.getSelectedIndex();
            }
            numValueOf = Integer.valueOf(selectedIndex);
        } else {
            numValueOf = null;
        }
        C1206100hNl c1206100hNl = new C1206100hNl(numValueOf, boundingBox, Boolean.valueOf(zLJIJJ), Boolean.valueOf(zLJIJJ), new InterfaceC850850XJg() { // from class: X.0hNf
            @Override // X.InterfaceC850850XJg
            public final void LIZ(int i, RectF rect) {
                FeedStructModel feedStructModelLJJIJL;
                ICachalotCard iCachalotCardLJJIII;
                String str;
                Object objCreateFailure;
                AiCardClientDataHolder localData;
                C850810XJc c850810XJc2;
                Intrinsics.checkNotNullParameter(rect, "rect");
                boundingBox.setSelectedIndex(i);
                C850820XJd c850820XJd2 = this.LJI;
                if (c850820XJd2 != null && (c850810XJc2 = c850820XJd2.LIZJ) != null) {
                    c850810XJc2.setSelectedIndex(i);
                }
                C1206030hNe c1206030hNe = this;
                InterfaceC1206070hNi interfaceC1206070hNi2 = c1206030hNe.LIZIZ;
                if (interfaceC1206070hNi2 != null && (feedStructModelLJJIJL = interfaceC1206070hNi2.LJJIJL(AFLambdaS384S0000000_26.get$arr$(81))) != null) {
                    InterfaceC1206070hNi interfaceC1206070hNi3 = c1206030hNe.LIZIZ;
                    Object obj = null;
                    if (interfaceC1206070hNi3 != null) {
                        iCachalotCardLJJIII = interfaceC1206070hNi3.LJJIII(feedStructModelLJJIJL);
                    } else {
                        iCachalotCardLJJIII = null;
                    }
                    if (iCachalotCardLJJIII instanceof InterfaceC896640Yzj) {
                        SearchAiQueryData searchAiQueryDataLIZ = c1206030hNe.LIZIZ.LIZ();
                        if (searchAiQueryDataLIZ != null && (localData = searchAiQueryDataLIZ.getLocalData()) != null) {
                            str = localData.c;
                        } else {
                            str = null;
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("search_id", str);
                            objCreateFailure = jSONObject.put("question_index", i);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.con.car.que1.que12", "sendyequeindcha", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj = objCreateFailure;
                        }
                        JSONObject jSONObject2 = (JSONObject) obj;
                        if (jSONObject2 != null) {
                            ((InterfaceC896640Yzj) iCachalotCardLJJIII).LJJJJLI("ai_switch_question", jSONObject2);
                        }
                    }
                }
                this.LIZJ("click_change_question");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("QueryQuestionHolder.SearchAiImageGalleryDialog.onSelect: index = ");
                sb.append(i);
                C1181130gjU.LIZJ("SearchAiQueryCard", StringBuilderCache.release(sb));
            }
        });
        C1200900hFN c1200900hFN = SearchAiImageGalleryDialog.Companion;
        Context context = this.LIZ;
        c1200900hFN.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SearchAiImageGalleryDialog(context, c2226908hE, c1206100hNl, bitmap));
        LIZJ("click_zoom_in_question");
    }
}
