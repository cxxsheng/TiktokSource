package X;

import Y.AObjectS152S0100000_14;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.RitTagTrack;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.ECUIConfig;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.ectag.ECTagLiveOptTextWidget;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OP2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OP2 extends AbstractC623640ORj {
    public final boolean c;
    public C0OOB d;
    public String e;
    public C623150OPm f;
    public C0OQ4 g;
    public ECTagLiveOptTextWidget h;

    @Override // X.AbstractC623640ORj, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C0OOB c0oob = this.d;
        if (c0oob != null) {
            c0oob.cancel();
        }
        this.d = null;
    }

    public final InterfaceC623030OPa V() {
        C0OV6 c0ov6;
        RealRoomController realRoomControllerLJJIIJ;
        EntryController entryControllerLJJIIJZLJL;
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null && (c0ov6 = explainCardViewModel.g) != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null && (entryControllerLJJIIJZLJL = realRoomControllerLJJIIJ.LJJIIJZLJL()) != null) {
            return entryControllerLJJIIJZLJL.LJJJJZ();
        }
        return null;
    }

    public C0OP2(boolean z) {
        this.c = z;
    }

    public static void W(ECUIPromotion eCUIPromotion) {
        C0OJP c0ojp;
        List<C0OJO> list;
        C0OJO c0ojo;
        Map<String, C0OJP> blockTag = eCUIPromotion.getBlockTag();
        if (blockTag != null && (c0ojp = blockTag.get("live_room_product_title_before")) != null && (list = c0ojp.LIZ) != null && (c0ojo = (C0OJO) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            c0ojo.LJ = true;
        }
    }

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        QLiveData<ECUIPromotion> qLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null && (qLiveData = explainCardViewModel.j) != null) {
            qLiveData.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 18));
        }
    }

    public final void U(Query query, List<ECRitTag> list) {
        ECUrlModel textIcon;
        String str;
        String textColor;
        String str2;
        String textColor2;
        ECRitTag eCRitTag;
        String textSplitorColor;
        RitTagTrack tagTrack;
        ECRitTag eCRitTag2;
        ECUIConfig uiConfig;
        RitTagTrack tagTrack2;
        List<String> urlList;
        int iLIZJ;
        SimpleDraweeView simpleDraweeView;
        ECRitTag eCRitTag3;
        ECUIConfig uiConfig2;
        ECRitTag eCRitTag4;
        List<String> text;
        ECUIConfig uiConfig3;
        List<String> text2;
        ECRitTag eCRitTag5;
        Query queryFind = query.find(R.id._4qi_res_0x7f0ac742);
        queryFind.gone();
        Query queryFind2 = query.find(R.id._26__res_0x7f0abd48);
        queryFind2.gone();
        Query queryFind3 = query.find(R.id._26__res_0x7f0abd49);
        queryFind3.gone();
        Query queryFind4 = query.find(R.id.of__res_0x7f0a60c7);
        queryFind4.gone();
        if (list.size() == 1 && (eCRitTag5 = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            textIcon = eCRitTag5.getTextIcon();
        } else {
            textIcon = null;
        }
        ECRitTag eCRitTag6 = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (eCRitTag6 == null || (text2 = eCRitTag6.getText()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) text2)) == null) {
            str = "";
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        ECRitTag eCRitTag7 = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (eCRitTag7 != null && (uiConfig3 = eCRitTag7.getUiConfig()) != null) {
            textColor = uiConfig3.getTextColor();
        } else {
            textColor = null;
        }
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(textColor);
        if (list.size() > 1 && (eCRitTag4 = list.get(1)) != null && (text = eCRitTag4.getText()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) text);
        } else {
            str2 = null;
        }
        if (list.size() > 1 && (eCRitTag3 = list.get(1)) != null && (uiConfig2 = eCRitTag3.getUiConfig()) != null) {
            textColor2 = uiConfig2.getTextColor();
        } else {
            textColor2 = null;
        }
        Integer numLIZIZ2 = ECColorUtils.LIZIZ(textColor2);
        ECRitTag eCRitTag8 = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (list.size() > 1) {
            eCRitTag = list.get(1);
        } else {
            eCRitTag = null;
        }
        if (textIcon != null && (urlList = textIcon.getUrlList()) != null && (!urlList.isEmpty())) {
            Integer numValueOf = Integer.valueOf(textIcon.getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                numValueOf = 12;
            }
            int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(numValueOf);
            Integer numValueOf2 = Integer.valueOf(textIcon.getWidth());
            if (numValueOf2.intValue() > 0) {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(numValueOf2);
            } else {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(12);
            }
            queryFind4.visible();
            ViewGroup viewGroup = (ViewGroup) queryFind4.view();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(viewGroup);
            List<String> urlList2 = textIcon.getUrlList();
            if (urlList2 != null) {
                for (String str3 : urlList2) {
                    if (viewGroup.getChildCount() < 2) {
                        if (viewGroup.getChildCount() == 0) {
                            SimpleDraweeView eCNetImageView = new ECNetImageView(getQContext().context());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCNetImageView, new LinearLayout.LayoutParams(iLIZJ2, iLIZJ));
                            ((GenericDraweeHierarchy) eCNetImageView.getHierarchy()).setRoundingParams(RoundingParams.asCircle());
                            eCNetImageView.setImageURI(str3);
                            simpleDraweeView = eCNetImageView;
                        } else {
                            C04ER c04er = new C04ER(getQContext().context());
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLIZJ2, iLIZJ);
                            layoutParams.leftMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(-2.5f));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04er, layoutParams);
                            c04er.getHierarchy().setRoundingParams(RoundingParams.asCircle());
                            c04er.setImageURI(str3);
                            c04er.setTopOffsetPercent(0.16666667f);
                            c04er.setRightOffsetPercent(0.375f);
                            simpleDraweeView = c04er;
                        }
                        viewGroup.addView(simpleDraweeView);
                    }
                }
            }
        }
        if (eCRitTag8 != null && (tagTrack2 = eCRitTag8.getTagTrack()) != null) {
            tagTrack2.setVisibile(true);
        }
        queryFind2.visible();
        queryFind2.text(str);
        if (numLIZIZ != null) {
            numLIZIZ.intValue();
            queryFind2.textColor(numLIZIZ.intValue());
        }
        if (str2 != null) {
            queryFind.visible();
            ECColorUtils eCColorUtils2 = ECColorUtils.INSTANCE;
            if (list.size() > 1 && (eCRitTag2 = list.get(1)) != null && (uiConfig = eCRitTag2.getUiConfig()) != null) {
                textSplitorColor = uiConfig.getTextSplitorColor();
            } else {
                textSplitorColor = null;
            }
            eCColorUtils2.getClass();
            Integer numLIZIZ3 = ECColorUtils.LIZIZ(textSplitorColor);
            if (numLIZIZ3 != null) {
                numLIZIZ3.intValue();
                queryFind.backgroundColor(numLIZIZ3.intValue());
            }
            queryFind3.visible();
            queryFind3.text(str2);
            if (numLIZIZ2 != null) {
                numLIZIZ2.intValue();
                queryFind3.textColor(numLIZIZ2.intValue());
            }
            if (eCRitTag != null && (tagTrack = eCRitTag.getTagTrack()) != null) {
                tagTrack.setVisibile(true);
            }
        }
    }
}
