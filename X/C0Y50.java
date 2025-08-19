package X;

import Y.ACListenerS34S0200000_21;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoPanelOuter;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.DcmInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Y50, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y50 extends SearchBasePresenter {
    public View i;
    public C0Y51 j;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        ImageView imageView;
        TextView textView;
        View view;
        SearchExtraStruct searchExtraStruct;
        String generalAbstract;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct2;
        VideoPanelOuter videoPanelOuter;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(model, "model");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w2__res_0x7f0a96b9);
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iv_icon);
        } else {
            imageView = null;
        }
        View view2 = this.i;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.w3a);
        } else {
            textView = null;
        }
        int i = 0;
        if (Intrinsics.areEqual(GeneralSearchAiRefineExp.LIZIZ(), "panel_search") && (aweme = getAweme()) != null && (searchExtraStruct2 = aweme.getSearchExtraStruct()) != null && (videoPanelOuter = searchExtraStruct2.getVideoPanelOuter()) != null) {
            ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
            if (utils.isNotNullOrEmpty(videoPanelOuter.getText()) && textView != null) {
                textView.setText(videoPanelOuter.getText());
            }
            if (utils.isNotNullOrEmpty(videoPanelOuter.getPanelIconUrl())) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) videoPanelOuter.getPanelIconUrl());
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (textView != null) {
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        marginLayoutParams3 = marginLayoutParams2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams3);
                }
            } else {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (textView != null) {
                    ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.setMarginStart(0);
                        marginLayoutParams3 = marginLayoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams3);
                }
            }
        }
        View view3 = this.i;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS34S0200000_21(view3, this, 2));
        }
        Aweme aweme2 = model.f8617m;
        if (aweme2 != null) {
            if (((Boolean) GeneralSearchAiRefineExp.LIZLLL.getValue()).booleanValue() && (searchExtraStruct = aweme2.getSearchExtraStruct()) != null && (generalAbstract = searchExtraStruct.getGeneralAbstract()) != null && ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(generalAbstract)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[entryVisibility] Visible ");
                sb.append(T(aweme2));
                Log.d("SearchAIRefineTagModule", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[entryVisibility] GONE ");
                sb2.append(T(aweme2));
                Log.i("SearchAIRefineTagModule", StringBuilderCache.release(sb2));
                i = 8;
            }
            View view4 = this.i;
            if (view4 != null) {
                view4.setVisibility(i);
            }
            if (!GeneralSearchVideoPlayerNative.LIZ() && !model.k) {
                C864730XpM.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.i);
            }
            if (i == 0 && (view = this.i) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Y4z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        ItemMobParam itemMobParam;
                        String str;
                        int i2;
                        Aweme aweme3;
                        Object objCreateFailure;
                        String str2;
                        String dcm;
                        C0Y50 c0y50 = this.a;
                        SearchCardParams searchCardParams = c0y50.h;
                        if (searchCardParams == null || (itemMobParam = searchCardParams.LIZJ()) == null) {
                            ItemMobParam.LJLIL.getClass();
                            itemMobParam = new ItemMobParam();
                        }
                        if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(itemMobParam.LJJIIZI)) {
                            str = itemMobParam.LJJIIZI;
                        } else if (!C21629519e6.LJJLIIJ(c0y50.getAweme())) {
                            str = "";
                        } else {
                            str = "aweme_video";
                        }
                        SearchCardParams searchCardParams2 = c0y50.h;
                        if (searchCardParams2 != null && (aweme3 = searchCardParams2.f8617m) != null) {
                            String strOptString = itemMobParam.LJJZ;
                            try {
                                objCreateFailure = new JSONObject(itemMobParam.LJIILIIL);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.h.AiRefineTagEventHelper$EventParam$Companion", "c", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            JSONObject jSONObject = new JSONObject();
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = jSONObject;
                            }
                            JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                            String authorUid = aweme3.getAuthorUid();
                            if ((authorUid == null || authorUid.length() <= 0) && ((authorUid = itemMobParam.LJJLIIIJILLIZJL) == null || authorUid.length() <= 0)) {
                                authorUid = jSONObject2.optString("author_id");
                            }
                            int awemeType = aweme3.getAwemeType();
                            String str3 = itemMobParam.LJII;
                            if (strOptString == null || strOptString.length() <= 0) {
                                strOptString = itemMobParam.LJIIIIZZ;
                                if (strOptString.length() <= 0) {
                                    strOptString = jSONObject2.optString("enter_method");
                                }
                            }
                            String aid = aweme3.getAid();
                            if ((aid == null || aid.length() <= 0) && ((aid = itemMobParam.LJJJJLL) == null || aid.length() <= 0)) {
                                aid = jSONObject2.optString("group_id");
                            }
                            String str4 = itemMobParam.LJIILJJIL;
                            String str5 = itemMobParam.LJIILLIIL;
                            int i3 = itemMobParam.LJIIZILJ;
                            String str6 = itemMobParam.LJIIL;
                            String str7 = itemMobParam.LJFF;
                            Object objInvoke = itemMobParam.LJJIIJ.invoke();
                            if (((String) objInvoke).length() <= 0) {
                                objInvoke = null;
                            }
                            String strOptString2 = (String) objInvoke;
                            if (strOptString2 == null) {
                                String strInvoke = itemMobParam.LJIL.invoke(aweme3);
                                if (strInvoke.length() <= 0) {
                                    strInvoke = null;
                                }
                                strOptString2 = strInvoke;
                                if (strOptString2 == null) {
                                    strOptString2 = jSONObject2.optString("search_result_id");
                                }
                            }
                            if (!C21629519e6.LJJLIIJ(aweme3)) {
                                str2 = "";
                            } else {
                                str2 = "a1128.b9768.c58056.d17026";
                            }
                            DcmInfo dcmInfo = aweme3.getDcmInfo();
                            if (dcmInfo == null || (dcm = dcmInfo.getDcm()) == null) {
                                dcm = "";
                            }
                            Intrinsics.checkNotNull(authorUid);
                            Intrinsics.checkNotNull(strOptString);
                            Intrinsics.checkNotNull(aid);
                            Intrinsics.checkNotNull(strOptString2);
                            i2 = 0;
                            c0y50.j = new C0Y51(awemeType, i3, authorUid, str3, strOptString, aid, str4, str5, str6, str7, strOptString2, str, dcm, str2);
                        } else {
                            i2 = 0;
                        }
                        C0Y51 c0y51 = this.a.j;
                        if (c0y51 != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ai_chat_button_position", "video_icon");
                            ILiveSplitEnterRoomUtils.Utils utils2 = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
                            if (utils2.isNotNullOrEmpty(c0y51.LJIIL)) {
                                jSONObject3.put("dcm", c0y51.LJIIL);
                            }
                            if (utils2.isNotNullOrEmpty(c0y51.LJIILIIL)) {
                                jSONObject3.put("btm", c0y51.LJIILIIL);
                            }
                            jSONObject3.put("enter_from", c0y51.LIZJ);
                            jSONObject3.put("group_id", c0y51.LJ);
                            jSONObject3.put("is_inner", i2);
                            jSONObject3.put("search_id", c0y51.LJIIIIZZ);
                            jSONObject3.put("search_result_id", c0y51.LJIIJ);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_show", jSONObject3, "com.ss.android.ugc.aweme.discover.helper.AiRefineTagEventHelper", "com.ss.android.ugc.aweme.discover.helper.AiRefineTagEventHelper", "aiChatBtnShowEvent", "(Lcom/ss/android/ugc/aweme/discover/helper/AiRefineTagEventHelper$EventParam;)V", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
