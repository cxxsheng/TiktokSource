package X;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMOnlineListLongClickFixSetting;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.OnlineListLongPressPopupWindow;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS117S1200000_36;
import kotlin.jvm.internal.ALambdaS63S1300000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y96, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850490y96 {
    public static final /* synthetic */ int LJ = 0;
    public RecommendFriendsInfo LIZ;
    public View LIZIZ;
    public boolean LIZJ;
    public OnlineListLongPressPopupWindow LIZLLL;

    public final void LIZLLL() {
        OnlineListLongPressPopupWindow onlineListLongPressPopupWindow = this.LIZLLL;
        if (onlineListLongPressPopupWindow != null && onlineListLongPressPopupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(onlineListLongPressPopupWindow);
            this.LIZLLL = null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0y97] */
    public final void LIZ(RecommendFriendsInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (!Intrinsics.areEqual(info, this.LIZ)) {
            if (((Boolean) IMOnlineListLongClickFixSetting.LIZ.getValue()).booleanValue()) {
                final ?? r2 = new Runnable() { // from class: X.0y97
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZLLL();
                    }
                };
                if (C236500oy.LIZ) {
                    if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        r2.run();
                    } else {
                        C470940ISb.LIZIZ(new Runnable() { // from class: X.0y98
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                r2.run();
                            }
                        });
                    }
                } else {
                    C470940ISb.LIZIZ(new Runnable() { // from class: X.0y99
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            r2.run();
                        }
                    });
                }
            } else {
                LIZLLL();
            }
        }
        this.LIZ = info;
    }

    public final void LIZIZ(String str, String str2) {
        boolean z;
        String str3;
        String strLJII;
        String strLJIILLIIL;
        RecommendFriendsInfo recommendFriendsInfo = this.LIZ;
        if (recommendFriendsInfo != null && recommendFriendsInfo.LJJIFFI()) {
            z = true;
        } else {
            z = false;
        }
        String str4 = "";
        if (z) {
            str3 = "private";
        } else {
            RecommendFriendsInfo recommendFriendsInfo2 = this.LIZ;
            if (recommendFriendsInfo2 == null || !recommendFriendsInfo2.LJIJJLI()) {
                str3 = "";
            } else {
                str3 = "group";
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", str3);
        RecommendFriendsInfo recommendFriendsInfo3 = this.LIZ;
        if (recommendFriendsInfo3 != null) {
            strLJII = recommendFriendsInfo3.LJII();
        } else {
            strLJII = null;
        }
        c1849320y7D.LJJIFFI("to_conversation_id", strLJII);
        RecommendFriendsInfo recommendFriendsInfo4 = this.LIZ;
        if (recommendFriendsInfo4 != null && (strLJIILLIIL = recommendFriendsInfo4.LJIILLIIL(false)) != null) {
            str4 = strLJIILLIIL;
        }
        c1849320y7D.LJJIFFI("to_user_id", str4);
        c1849320y7D.LJJIFFI("type", str);
        c1849320y7D.LJJIFFI("event_type", str2);
        C1866710yZG.LJFF("online_board_cell_long_press_more", c1849320y7D.builder());
    }

    public final void LIZJ(View anchorView, String str) {
        Context context;
        boolean z;
        String str2;
        String strLJII;
        String strLJIILLIIL;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        RecommendFriendsInfo recommendFriendsInfo = this.LIZ;
        if (recommendFriendsInfo == null) {
            return;
        }
        View view = this.LIZIZ;
        Context context2 = null;
        String strValueOf = null;
        if (view != null && (context = view.getContext()) != null && (context instanceof Activity)) {
            RecommendFriendsInfo recommendFriendsInfo2 = this.LIZ;
            if (recommendFriendsInfo2 != null && recommendFriendsInfo2.LJJIFFI()) {
                z = true;
            } else {
                z = false;
            }
            String str3 = "";
            if (z) {
                str2 = "private";
            } else {
                RecommendFriendsInfo recommendFriendsInfo3 = this.LIZ;
                if (recommendFriendsInfo3 == null || !recommendFriendsInfo3.LJIJJLI()) {
                    str2 = "";
                } else {
                    str2 = "group";
                }
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("chat_type", str2);
            RecommendFriendsInfo recommendFriendsInfo4 = this.LIZ;
            if (recommendFriendsInfo4 != null) {
                strLJII = recommendFriendsInfo4.LJII();
            } else {
                strLJII = null;
            }
            c1849320y7D.LJJIFFI("to_conversation_id", strLJII);
            RecommendFriendsInfo recommendFriendsInfo5 = this.LIZ;
            if (recommendFriendsInfo5 != null && (strLJIILLIIL = recommendFriendsInfo5.LJIILLIIL(false)) != null) {
                str3 = strLJIILLIIL;
            }
            c1849320y7D.LJJIFFI("to_user_id", str3);
            c1849320y7D.LJJIFFI("type", str);
            C1866710yZG.LJFF("online_board_cell_long_press", c1849320y7D.builder());
            AhaUtil.Companion.getClass();
            Hardware.LIZ.vibrate().getClass();
            C559490LqC.LIZIZ(25L);
            ArrayList arrayList = new ArrayList();
            if (recommendFriendsInfo.LJI() == 1) {
                String string = context.getString(R.string.__res_0x7f1145ce);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(new C1853590yE6(recommendFriendsInfo, R.drawable.im_ic_online_list_long_press_menu_profile_small, string, new ALambdaS117S1200000_36(recommendFriendsInfo, this, str, 5)));
            }
            long jLJ = C1754620veT.LJ(recommendFriendsInfo.LJII());
            C0FF8 c0ff8 = new C0FF8();
            if (jLJ > 0) {
                strValueOf = String.valueOf(jLJ);
            }
            c0ff8.LIZ.LIZ = strValueOf;
            c0ff8.LIZ.LIZIZ = recommendFriendsInfo.LJIIL();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "OnlineListLongClickHelper-configActionItems";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS63S1300000_36(this, (C1850490y96) arrayList, (List<C1853590yE6>) recommendFriendsInfo, (RecommendFriendsInfo) str, (String) 2));
            OnlineListLongPressPopupWindow onlineListLongPressPopupWindow = new OnlineListLongPressPopupWindow(context, arrayList);
            onlineListLongPressPopupWindow.LIZLLL(anchorView);
            onlineListLongPressPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0y9A
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    this.a.LIZLLL = null;
                }
            });
            this.LIZLLL = onlineListLongPressPopupWindow;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLongClick, context is illegal:");
        View view2 = this.LIZIZ;
        if (view2 != null) {
            context2 = view2.getContext();
        }
        sb.append(context2);
        IMLog.LIZIZ("OnlineListLongPressHelp", StringBuilderCache.release(sb));
    }
}
