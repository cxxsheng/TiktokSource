package X;

import Y.ACListenerS57S0100000_20;
import Y.ACListenerS87S0100000_51;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ixigua.utility.JsonUtil;
import com.ixigua.utility.XGUIUtils;
import com.ixigua.videomanage.entity.CreateVideoItem;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;

/* renamed from: X.1GxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2353181GxF extends RecyclerView.ViewHolder {
    public final Context a;
    public final View b;
    public final boolean c;
    public CreateVideoItem d;
    public String e;
    public InterfaceC2353271GxO f;
    public final int g;
    public boolean h;
    public boolean i;
    public final ACListenerS57S0100000_20 j;

    public final void i2() {
        String str = this.d.mDYItemID;
        if (TextUtils.isEmpty(str)) {
            str = this.d.mDYNewItemID;
        }
        C492601pB.onEvent("click_go_detail", "author_id", String.valueOf(this.e), "group_id", String.valueOf(this.d.mGroupId), "item_id", str, "enter_from", "content_management_list_page", "incentive_user", String.valueOf(this.d.mRewardProjectStatus));
        C1345760l11.LIZ().LIZLLL(this.a, str);
    }

    public final void j2() {
        C492601pB.onEvent("delete_my_video", JsonUtil.buildJsonObject("group_id", String.valueOf(this.d.mGroupId), "author_id", String.valueOf(this.e), "category_name", "content_management_list_page", "video_status", C2330241G3f.LIZ(this.d), "incentive_user", String.valueOf(this.d.mRewardProjectStatus)));
        InterfaceC2353271GxO interfaceC2353271GxO = this.f;
        if (interfaceC2353271GxO != null) {
            interfaceC2353271GxO.LIZ(this.d);
        }
    }

    public final void l2(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseVideoManageHolder >>> ");
        sb.append(str);
        ALog.i("aweme_video_sync", StringBuilderCache.release(sb));
    }

    public C2353181GxF(final Context context, View view) {
        super(view);
        this.e = "";
        this.h = true;
        C2353191GxG c2353191GxG = (C2353191GxG) this;
        this.j = new ACListenerS57S0100000_20(c2353191GxG, CameraPositionSearchWaitTime.DEFAULT);
        this.a = context;
        this.b = view;
        this.c = true;
        this.g = Math.min(UIUtils.getScreenWidth(context), UIUtils.getScreenHeight(context)) - ((int) UIUtils.dip2Px(context, 195.0f));
        new Object(context) { // from class: X.155T
            {
                new SimpleDateFormat("MM-dd HH:mm");
                context.getString(R.string.__res_0x7f118574);
                context.getString(R.string.__res_0x7f118573);
                context.getString(R.string.__res_0x7f118576);
                context.getString(R.string.__res_0x7f118572);
                context.getString(R.string.__res_0x7f118577);
                context.getString(R.string.__res_0x7f118575);
                context.getString(R.string.__res_0x7f118578);
            }
        };
        try {
            this.e = C1345780l13.LIZ().LIZJ(context);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4gm_res_0x7f0ac5b5), new ACListenerS87S0100000_51(c2353191GxG, 21));
        c2353191GxG.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4f__res_0x7f0ac5a7);
        c2353191GxG.l = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.zd_);
        c2353191GxG.f4943m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4e2_res_0x7f0ac573);
        c2353191GxG.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4jc_res_0x7f0ac623);
        c2353191GxG.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4la_res_0x7f0ac671);
        c2353191GxG.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4e1_res_0x7f0ac572);
        c2353191GxG.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4gw_res_0x7f0ac5bf);
        c2353191GxG.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.zkr);
        c2353191GxG.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.f_b);
        c2353191GxG.f4944t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.yz8);
        c2353191GxG.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4gp_res_0x7f0ac5b8);
        c2353191GxG.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4fk_res_0x7f0ac589);
        c2353191GxG.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4fl_res_0x7f0ac58a);
        c2353191GxG.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4g__res_0x7f0ac5ce);
        c2353191GxG.B = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4do_res_0x7f0ac53d);
        c2353191GxG.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4ew_res_0x7f0ac56d);
        c2353191GxG.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4ex_res_0x7f0ac56e);
        c2353191GxG.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.l0x);
        c2353191GxG.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.gc7);
        c2353191GxG.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._5b4_res_0x7f0acb4e);
        c2353191GxG.f4942O = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.h1e);
        c2353191GxG.P = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.h1d);
        c2353191GxG.E = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._5bj_res_0x7f0acb39);
        c2353191GxG.F = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._5bo_res_0x7f0acb3e);
        c2353191GxG.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._5a__res_0x7f0acb2f);
        c2353191GxG.H = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.gcg);
        c2353191GxG.I = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.gcq);
        c2353191GxG.f4941J = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.gcb);
        c2353191GxG.K = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.gch);
        c2353191GxG.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.gcs);
        c2353191GxG.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.gcc);
        c2353191GxG.N = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.gc0);
        c2353191GxG.Q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id._4h__res_0x7f0ac5f7);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2353191GxG.b, R.id.fwc);
        c2353191GxG.R = recyclerView;
        final Context context2 = c2353191GxG.a;
        recyclerView.setLayoutManager(new LinearLayoutManager(context2) { // from class: X.1GxH
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
    }

    public final void k2(TextView textView, TextView textView2, TextView textView3, int i, boolean z, boolean z2) {
        int i2;
        int i3;
        String strH2;
        String displayCount;
        int i4;
        int i5;
        boolean z3;
        CreateVideoItem createVideoItem = this.d;
        if (createVideoItem == null) {
            return;
        }
        String displayCount2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        if (z) {
            boolean z4 = true;
            if (createVideoItem.mIsNewAuthor && !createVideoItem.mIsRewardAuthor) {
                strH2 = XGUIUtils.getDisplayCount(createVideoItem.mPlayCount);
                C0O3K.LIZ(textView);
                textView.setPadding(0, 3, 0, -4);
                textView.setTextSize(14.0f);
                i4 = 1;
                i5 = 2;
            } else if (i == 1) {
                long j = createVideoItem.mIncome;
                if (createVideoItem.mIncomeComposition == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i4 = 1;
                i5 = 2;
                strH2 = h2(textView, z, z2, j, z3, false);
            } else {
                i4 = 1;
                i5 = 2;
                if (i == 2) {
                    long j2 = createVideoItem.mDYIncome;
                    if (createVideoItem.mIncomeComposition == 0) {
                        z4 = false;
                    }
                    strH2 = h2(textView, z, z2, j2, z4, false);
                } else {
                    strH2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                }
            }
            CreateVideoItem createVideoItem2 = this.d;
            if (createVideoItem2.mIsNewAuthor && !createVideoItem2.mIsRewardAuthor) {
                displayCount = XGUIUtils.getDisplayCount(createVideoItem2.mCommentCount);
                displayCount2 = XGUIUtils.getDisplayCount(this.d.mDiggCount);
            } else if (i != i4) {
                if (i != i5) {
                    displayCount = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                    i2 = 3;
                    i3 = -4;
                } else {
                    displayCount = XGUIUtils.getDisplayCount(createVideoItem2.mDYPlayCount);
                    displayCount2 = XGUIUtils.getDisplayCount(this.d.mDYCommentCount);
                }
            } else {
                displayCount = XGUIUtils.getDisplayCount(createVideoItem2.mPlayCount);
                displayCount2 = XGUIUtils.getDisplayCount(this.d.mCommentCount);
            }
            i3 = -4;
            i2 = 3;
        } else {
            C0O3K.LIZ(textView);
            i2 = 3;
            i3 = -4;
            textView.setPadding(0, 3, 0, -4);
            textView.setTextSize(14.0f);
            strH2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            displayCount = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        C0O3K.LIZ(textView2);
        C0O3K.LIZ(textView3);
        textView2.setPadding(0, i2, 0, i3);
        textView3.setPadding(0, i2, 0, i3);
        UIUtils.setText(textView, strH2);
        UIUtils.setText(textView2, displayCount);
        UIUtils.setText(textView3, displayCount2);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0106 A[PHI: r8
      0x0106: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v3 java.lang.String) binds: [B:36:0x00de, B:28:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String h2(android.widget.TextView r19, boolean r20, boolean r21, long r22, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2353181GxF.h2(android.widget.TextView, boolean, boolean, long, boolean, boolean):java.lang.String");
    }
}
