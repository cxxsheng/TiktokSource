package X;

import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.livesdk.end.CommonLiveEndData;
import com.bytedance.android.livesdk.end.EcomWindowRankGuideCardData;
import com.bytedance.android.livesdk.end.EcomWindowRankItem;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028700cld implements InterfaceC1028730clg<EcomWindowRankGuideCardData> {
    public final EcomWindowRankGuideCardData LIZ;
    public ConstraintLayout LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;
    public final List<SimpleDraweeView> LJ = new ArrayList();
    public final Context LJFF = AppContextManager.INSTANCE.getApplicationContext();

    public C1028700cld(EcomWindowRankGuideCardData ecomWindowRankGuideCardData) {
        this.LIZ = ecomWindowRankGuideCardData;
    }

    @Override // X.InterfaceC1028730clg
    public final LiveEndPageData LIZ(CommonLiveEndData commonLiveEndData) {
        Object objCreateFailure;
        String strLIZLLL;
        int iLJ;
        int iLIZ;
        List<Integer> listEmptyList;
        List<String> listEmptyList2;
        List listTake;
        Object objFirstOrNull;
        LiveEndPageData liveEndPageData = new LiveEndPageData();
        try {
            String str = C595330NGm.LIZ;
            Gson gson = new Gson();
            Object obj = "";
            try {
                Object obj2 = ExperimentEntityUtiilKt.setting("live_end_page_window_card_setting", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                obj = obj2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.liv84.se.win7", "gwicarcon", "java/lang/Exception", ProfileManager.VERSION);
            }
            objCreateFailure = (C1028760clj) gson.fromJson((String) obj, new TypeToken<C1028760clj>() { // from class: X.0cle
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.liv84.se.win7", "gdefpagd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ConstraintLayout constraintLayout = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1028760clj c1028760clj = (C1028760clj) objCreateFailure;
        if (c1028760clj != null) {
            strLIZLLL = c1028760clj.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        liveEndPageData.setTopView(strLIZLLL);
        int i = 0;
        if (c1028760clj != null) {
            iLJ = c1028760clj.LJ();
        } else {
            iLJ = 0;
        }
        liveEndPageData.setWidth(iLJ);
        if (c1028760clj != null) {
            iLIZ = c1028760clj.LIZ();
        } else {
            iLIZ = 0;
        }
        liveEndPageData.setHeight(iLIZ);
        if (c1028760clj == null || (listEmptyList = c1028760clj.LIZJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        liveEndPageData.setMargins(listEmptyList);
        if (c1028760clj == null || (listEmptyList2 = c1028760clj.LIZIZ()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        liveEndPageData.setHideViews(listEmptyList2);
        View viewInflate = LayoutInflater.from(this.LJFF).inflate(R.layout.__res_0x7f0d0f38, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vna);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vne);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vm9), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vm__res_0x7f0a8de0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        List<SimpleDraweeView> list = this.LJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vm_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ((ArrayList) list).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        List<SimpleDraweeView> list2 = this.LJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vm__res_0x7f0a8de2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ((ArrayList) list2).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        List<SimpleDraweeView> list3 = this.LJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vm__res_0x7f0a8de3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ((ArrayList) list3).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        EcomWindowRankGuideCardData ecomWindowRankGuideCardData = this.LIZ;
        if (ecomWindowRankGuideCardData != null) {
            new C1028680clb("show_store_entrance", this).LJI();
            ConstraintLayout constraintLayout2 = this.LIZIZ;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("windowRankContainer");
                constraintLayout2 = null;
            }
            Intrinsics.checkNotNullParameter(constraintLayout2, "<this>");
            UIUtils.setViewVisibility(constraintLayout2, 0);
            String cardText = ecomWindowRankGuideCardData.getCardText();
            if (cardText != null) {
                TextView textView = this.LIZJ;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                    textView = null;
                }
                textView.setText(cardText);
            }
            String jumpTipText = ecomWindowRankGuideCardData.getJumpTipText();
            if (jumpTipText != null) {
                TextView textView2 = this.LIZLLL;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jumpText");
                    textView2 = null;
                }
                textView2.setText(jumpTipText);
            }
            List<EcomWindowRankItem> rankItems = ecomWindowRankGuideCardData.getRankItems();
            if (rankItems != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : rankItems) {
                    if (((EcomWindowRankItem) obj3).getProductImgs() != null && (!r0.isEmpty())) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() >= 3 && (listTake = CollectionsKt___CollectionsKt.take(arrayList, 3)) != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                    Iterator it = listTake.iterator();
                    while (it.hasNext()) {
                        List<String> productImgs = ((EcomWindowRankItem) it.next()).getProductImgs();
                        if (productImgs != null) {
                            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) productImgs);
                        } else {
                            objFirstOrNull = null;
                        }
                        arrayList2.add(objFirstOrNull);
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1894460zI1 c1894460zI1 = C1894460zI1.LIZ;
                        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) ((ArrayList) this.LJ).get(i);
                        c1894460zI1.getClass();
                        IECHostFrescoService.DefaultImpls.bindImage(c1894460zI1, simpleDraweeView, (String) next);
                        i = i2;
                    }
                }
            }
            ConstraintLayout constraintLayout3 = this.LIZIZ;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("windowRankContainer");
            } else {
                constraintLayout = constraintLayout3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS37S0200000_24(this, ecomWindowRankGuideCardData, 28));
        }
        liveEndPageData.setContent(viewInflate);
        return liveEndPageData;
    }
}
