package X;

import O.O;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.GroupInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.WallBg;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0arh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955580arh extends AbstractC955600arj {
    public final InterfaceC954850aqW LIZIZ;
    public ViewGroup LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public View LJFF;
    public TextView LJI;
    public HSImageView LJII;
    public HSImageView LJIIIIZZ;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.LocalLifeGroupShop.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        InterfaceC954800aqR interfaceC954800aqR = this.LIZ;
        if (interfaceC954800aqR != null) {
            interfaceC954800aqR.removeView(this.LIZJ);
        }
    }

    public C955580arh(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R.drawable.__res_0x7f086352);
        }
        HSImageView hSImageView = this.LJII;
        if (hSImageView != null) {
            C953670aoc.LIZIZ(hSImageView);
        }
        HSImageView hSImageView2 = this.LJII;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(8);
        }
        View view = this.LJFF;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.LJI;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LIZLLL(newUser);
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        View viewLIZIZ;
        TextPaint paint;
        ALogger.i("ProfileLocalLifeGroupShopComponent", "ProfileLocalLifeGroupShopComponent initView");
        if (ProfilePreInflateUtil.LIZ()) {
            viewLIZIZ = ((C955080aqt) interfaceC954800aqR).LIZJ(ProfilePreInflateViewInfo.TTLIVE_PROFILE_LOCAL_LIFE, true);
        } else {
            viewLIZIZ = ((C955080aqt) interfaceC954800aqR).LIZIZ(R.layout.__res_0x7f0d406d, true);
        }
        if (viewLIZIZ != null) {
            this.LIZJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.root);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.x9k);
            this.LIZLLL = textView;
            if (textView != null && (paint = textView.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
            this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.x8s);
            this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.x7__res_0x7f0a9ddf);
            this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.x92);
            this.LJII = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.v_n_res_0x7f0a9194);
            this.LJIIIIZZ = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.tsa);
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<IImageModel> icons;
        IImageModel icon;
        String gradientStart;
        String gradientEnd;
        Drawable background;
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(user, "user");
        final GroupInfo groupInfo = user.groupInfo;
        if (groupInfo == null) {
            ALogger.e("ProfileLocalLifeGroupShopComponent", "ProfileLocalLifeGroupShopComponent bindUserData, but groupInfo is null");
            return;
        }
        WallBg groupWallBg = groupInfo.getGroupWallBg();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (groupWallBg != null && (gradientStart = groupWallBg.getGradientStart()) != null && gradientStart.length() != 0 && (gradientEnd = groupWallBg.getGradientEnd()) != null && gradientEnd.length() != 0) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(groupWallBg.getGradientEnd());
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(groupWallBg.getGradientEnd());
                ViewGroup viewGroup = this.LIZJ;
                if (viewGroup != null) {
                    background = viewGroup.getBackground();
                } else {
                    background = null;
                }
                if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                    gradientDrawable.mutate();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setGradientType(0);
                    gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                    gradientDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2});
                    ViewGroup viewGroup2 = this.LIZJ;
                    if (viewGroup2 != null) {
                        viewGroup2.setBackground(gradientDrawable);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.bus1.pro58", "paiba", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ProfileLocalLifeGroupShopComponent", O.C("paint background error: ", e.getMessage()));
            }
        }
        WallBg groupWallBg2 = groupInfo.getGroupWallBg();
        if (groupWallBg2 != null && (icon = groupWallBg2.getIcon()) != null) {
            HSImageView hSImageView = this.LJII;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            HSImageView hSImageView2 = this.LJII;
            if (hSImageView2 != null) {
                LayoutParamExtensionsKt.LJIILL(hSImageView2, UtilityKotlinExtentionsKt.LJIIJ(icon.getWidth()));
            }
            HSImageView hSImageView3 = this.LJII;
            if (hSImageView3 != null) {
                LayoutParamExtensionsKt.LJIIJ(hSImageView3, UtilityKotlinExtentionsKt.LJIIJ(icon.getHeight()));
            }
            ImageLoader.LJFF(this.LJII, icon);
        }
        GroupInfo.GroupHeaderInfo groupHeaderInfo = groupInfo.getGroupHeaderInfo();
        if (groupHeaderInfo != null) {
            TextView textView = this.LIZLLL;
            if (textView != null) {
                textView.setText(groupHeaderInfo.getName());
            }
            TextView textView2 = this.LJ;
            if (textView2 != null) {
                textView2.setText(groupHeaderInfo.getGoods());
            }
            String sale = groupHeaderInfo.getSale();
            if (sale != null && sale.length() != 0) {
                View view = this.LJFF;
                if (view != null) {
                    view.setVisibility(0);
                }
                TextView textView3 = this.LJI;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                TextView textView4 = this.LJI;
                if (textView4 != null) {
                    textView4.setText(groupHeaderInfo.getSale());
                }
            }
        }
        C953670aoc.LJ(this.LIZLLL, groupInfo.getTitleColor());
        ViewGroup viewGroup3 = this.LIZJ;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.x91);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        C953670aoc.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, groupInfo.getTitleColor());
        ViewGroup viewGroup4 = this.LIZJ;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.x8u);
        }
        C953670aoc.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, groupInfo.getContentColor());
        ViewGroup viewGroup5 = this.LIZJ;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new AbstractViewOnClickListenerC955610ark() { // from class: X.0ari
                /* JADX WARN: Removed duplicated region for block: B:100:0x0213 A[PHI: r5
                  0x0213: PHI (r5v7 java.lang.String) = (r5v1 java.lang.String), (r5v8 java.lang.String) binds: [B:99:0x0211, B:97:0x020d] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:104:0x021f A[PHI: r5
                  0x021f: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v7 java.lang.String), (r5v7 java.lang.String) binds: [B:99:0x0211, B:101:0x0217, B:103:0x021d] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:106:0x0223 A[PHI: r4 r5
                  0x0223: PHI (r4v4 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String) binds: [B:105:0x0221, B:103:0x021d] A[DONT_GENERATE, DONT_INLINE]
                  0x0223: PHI (r5v6 java.lang.String) = (r5v2 java.lang.String), (r5v7 java.lang.String) binds: [B:105:0x0221, B:103:0x021d] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:110:0x022f A[PHI: r4 r5
                  0x022f: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:105:0x0221, B:107:0x0227, B:109:0x022d] A[DONT_GENERATE, DONT_INLINE]
                  0x022f: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v6 java.lang.String), (r5v6 java.lang.String) binds: [B:105:0x0221, B:107:0x0227, B:109:0x022d] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:51:0x0111 A[PHI: r5
                  0x0111: PHI (r5v16 java.lang.String) = (r5v10 java.lang.String), (r5v17 java.lang.String) binds: [B:50:0x010f, B:48:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:55:0x011d A[PHI: r5
                  0x011d: PHI (r5v11 java.lang.String) = (r5v10 java.lang.String), (r5v16 java.lang.String), (r5v16 java.lang.String) binds: [B:50:0x010f, B:52:0x0115, B:54:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0121 A[PHI: r4 r5
                  0x0121: PHI (r4v10 java.lang.String) = (r4v7 java.lang.String), (r4v11 java.lang.String) binds: [B:56:0x011f, B:54:0x011b] A[DONT_GENERATE, DONT_INLINE]
                  0x0121: PHI (r5v15 java.lang.String) = (r5v11 java.lang.String), (r5v16 java.lang.String) binds: [B:56:0x011f, B:54:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:61:0x012d A[PHI: r4 r5
                  0x012d: PHI (r4v8 java.lang.String) = (r4v7 java.lang.String), (r4v10 java.lang.String), (r4v10 java.lang.String) binds: [B:56:0x011f, B:58:0x0125, B:60:0x012b] A[DONT_GENERATE, DONT_INLINE]
                  0x012d: PHI (r5v12 java.lang.String) = (r5v11 java.lang.String), (r5v15 java.lang.String), (r5v15 java.lang.String) binds: [B:56:0x011f, B:58:0x0125, B:60:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.AbstractViewOnClickListenerC955610ark
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.view.View r20) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 669
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C955590ari.LIZ(android.view.View):void");
                }
            });
        }
        GroupInfo.GroupHeaderInfo groupHeaderInfo2 = groupInfo.getGroupHeaderInfo();
        if (groupHeaderInfo2 != null && (icons = groupHeaderInfo2.getIcons()) != null && !icons.isEmpty()) {
            HSImageView hSImageView4 = this.LJIIIIZZ;
            if (hSImageView4 != null) {
                hSImageView4.setVisibility(0);
            }
            ImageLoader.LJFF(this.LJIIIIZZ, icons.get(0));
            return;
        }
        HSImageView hSImageView5 = this.LJIIIIZZ;
        if (hSImageView5 == null) {
            return;
        }
        hSImageView5.setVisibility(8);
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        boolean z;
        Object obj;
        GroupInfo.GroupHeaderInfo groupHeaderInfo;
        List<IImageModel> icons;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Map<String, String> buryPoint;
        String str10;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(user, "user");
        if (!ProfileContextKt.LJIIJ(this.LIZIZ)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", "livebroadcasting");
            linkedHashMap.put("enter_method", "personal_card");
            GroupInfo groupInfo = user.groupInfo;
            if (groupInfo != null && groupInfo.getGroupType() == 1) {
                z = true;
            } else {
                z = false;
            }
            String str11 = "0";
            if (z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("showcase_type", obj);
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            String currentUserIdStr = null;
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            }
            if (Intrinsics.areEqual(currentUserIdStr, this.LIZIZ.getRoom().getOwnerUserIdStr())) {
                str11 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_anchor", str11);
            MiddlewareLiveLogger.inst().sendLogNoPrefix("life_showcase_entrance_show", linkedHashMap, IRoom.class, C274780Aj3.class);
            GroupInfo groupInfo2 = user.groupInfo;
            if (groupInfo2 != null && (groupHeaderInfo = groupInfo2.getGroupHeaderInfo()) != null && (icons = groupHeaderInfo.getIcons()) != null && !icons.isEmpty()) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Map<String, String> map = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap();
                String str12 = "";
                if (map == null || (str = map.get("enter_from_merge")) == null) {
                    str = "";
                }
                linkedHashMap2.put("enter_from_merge", str);
                if (map == null || (str2 = map.get("enter_method")) == null) {
                    str2 = "";
                }
                linkedHashMap2.put("enter_method", str2);
                if (map == null || (str3 = map.get("action_type")) == null) {
                    str3 = "";
                }
                linkedHashMap2.put("action_type", str3);
                if (map == null || (str4 = map.get("video_id")) == null) {
                    str4 = "";
                }
                linkedHashMap2.put("video_id", str4);
                Map<String, String> map2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class).getMap();
                if (map2 == null || (str5 = map2.get("anchor_id")) == null) {
                    str5 = "";
                }
                linkedHashMap2.put("anchor_id", str5);
                if (map2 == null || (str6 = map2.get("room_id")) == null) {
                    str6 = "";
                }
                linkedHashMap2.put("room_id", str6);
                if (map2 == null || (str7 = map2.get("request_id")) == null) {
                    str7 = "";
                }
                linkedHashMap2.put("request_id", str7);
                if (map2 == null || (str8 = map2.get("log_pb")) == null) {
                    str8 = "";
                }
                linkedHashMap2.put("log_pb", str8);
                if (map2 == null || (str9 = map2.get("is_life")) == null) {
                    str9 = "";
                }
                linkedHashMap2.put("is_life", str9);
                Map<String, String> map3 = MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class).getMap();
                if (map3 != null && (str10 = map3.get("is_other_channel")) != null) {
                    str12 = str10;
                }
                linkedHashMap2.put("is_other_channel", str12);
                GroupInfo groupInfo3 = user.groupInfo;
                if (groupInfo3 != null && (buryPoint = groupInfo3.getBuryPoint()) != null) {
                    linkedHashMap2.putAll(buryPoint);
                }
                C0BZY.LIZJ().getIHostLiveLocalLife().LIZ(linkedHashMap2);
            }
        }
        this.LIZIZ.bi(TrackArea.BottomOperatingArea, "local_life");
    }

    public final void LJIIJJI(GroupInfo groupInfo, Uri.Builder builder) {
        IMiddlewareHostAction iMiddlewareHostAction;
        String nativeItem;
        if (groupInfo.getGroupType() == 1 && (iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) != null && (nativeItem = iMiddlewareHostAction.getNativeItem("spu_detail_list_sort")) != null && nativeItem.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(nativeItem);
                String idStr = this.LIZIZ.I().baseProfileInfo.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                String strOptString = jSONObject.optString(idStr, "");
                if (strOptString != null && strOptString.length() != 0) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    String strOptString2 = jSONObject2.optString("expire", "0");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (System.currentTimeMillis() > Long.parseLong(strOptString2)) {
                        return;
                    }
                    builder.appendQueryParameter("spu_list_order_by", jSONObject2.optString("spu_list_order_by", ""));
                    builder.appendQueryParameter("spu_list_order_type", jSONObject2.optString("spu_list_order_type", ""));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.bus1.pro58", "pusorifosho1", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "ProfileLocalLifeGroupShopComponent: parse sort info error");
            }
        }
    }
}
