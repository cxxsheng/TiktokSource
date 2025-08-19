package com.bytedance.android.live.broadcast.view;

import X.C059M;
import X.C1440070nT8;
import X.C1440080nT9;
import X.C1448410nga;
import X.C1484260ocP;
import X.C14H2;
import X.C1621630sBy;
import X.C261910A8c;
import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.AnchorApplyDetail;
import com.bytedance.android.live.broadcast.viewmodel.PreviewCompanionPermissionContext;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FansCountDialog extends CompanionPermissionDialog {
    public LinearLayout line1Layout;
    public final PreviewCompanionPermissionContext permissionContext;
    public LinearLayout ruleDescLayout;
    public final String tag;
    public TextView textRuleDescTitle;

    public final PreviewCompanionPermissionContext getPermissionContext() {
        return this.permissionContext;
    }

    @Override // com.bytedance.android.live.broadcast.view.CompanionPermissionDialog
    public int paddingTop() {
        return C1621630sBy.LIZJ(24.0f);
    }

    @Override // com.bytedance.android.live.broadcast.view.CompanionPermissionDialog
    /* renamed from: getTitle */
    public String mo293getTitle() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119409);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.live.broadcast.view.CompanionPermissionDialog
    public void loadContentLayout(FrameLayout frameLayout) throws Throwable {
        AnchorApplyDetail anchorApplyDetail;
        List<C261910A8c> list;
        Object next;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        boolean z = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d38ec, frameLayout, true);
        this.textRuleDescTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wld);
        this.line1Layout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.odp);
        this.ruleDescLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ogh);
        Iterator<String> it = C059M.LIZ.getValue().LIZIZ().iterator();
        while (it.hasNext()) {
            String next2 = it.next();
            TextView textView = new TextView(getContext());
            textView.setText(Html.fromHtml(next2));
            textView.setTextSize(14.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = C1621630sBy.LIZJ(7.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            LinearLayout linearLayout = this.ruleDescLayout;
            if (linearLayout != null) {
                linearLayout.addView(textView);
            }
        }
        C1448410nga c1448410nga = this.permissionContext.j;
        if (c1448410nga != null && (anchorApplyDetail = c1448410nga.LIZJ) != null && (list = anchorApplyDetail.b) != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((C261910A8c) next).b == C261910A8c.g) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C261910A8c c261910A8c = (C261910A8c) next;
            if (c261910A8c != null) {
                try {
                    C1440070nT8 c1440070nT8 = (C1440070nT8) JsonUtil.parseObject(c261910A8c.e, C1440070nT8.class);
                    if (c1440070nT8 == null) {
                        String str = this.tag;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("解析extra字段出错, extra is: ");
                        sb.append(c261910A8c.e);
                        C1484260ocP.LIZIZ(str, StringBuilderCache.release(sb), false);
                        return;
                    }
                    List<C1440080nT9> listLIZ = c1440070nT8.LIZ();
                    if (listLIZ != null) {
                        for (C1440080nT9 c1440080nT9 : listLIZ) {
                            if (!z) {
                                View view = new View(getContext());
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C1621630sBy.LIZJ(1.0f), C1621630sBy.LIZJ(15.0f));
                                layoutParams2.leftMargin = C1621630sBy.LIZJ(4.0f);
                                layoutParams2.rightMargin = C1621630sBy.LIZJ(4.0f);
                                layoutParams2.gravity = 16;
                                layoutParams2.leftMargin = C1621630sBy.LIZJ(12.0f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                                view.setBackground(getContext().getResources().getDrawable(R.color.__res_0x7f061daf));
                                LinearLayout linearLayout2 = this.line1Layout;
                                if (linearLayout2 != null) {
                                    linearLayout2.addView(view);
                                }
                            }
                            TextView textView2 = new TextView(getContext());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c1440080nT9.LIZ());
                            sb2.append(' ');
                            sb2.append(c1440080nT9.LIZJ());
                            textView2.setText(StringBuilderCache.release(sb2));
                            if (C14H2.LIZ(c1440080nT9.LIZ(), c1440070nT8.LIZIZ())) {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061db0);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061dae);
                            }
                            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            textView2.setTextSize(15.0f);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                            if (!z) {
                                layoutParams3.leftMargin = C1621630sBy.LIZJ(12.0f);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams3);
                            LinearLayout linearLayout3 = this.line1Layout;
                            if (linearLayout3 != null) {
                                linearLayout3.addView(textView2);
                            }
                            if (z) {
                                z = false;
                            }
                        }
                    }
                } catch (JsonParseException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.fan10", "locon2lay", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("解析extra字段出错: ");
                    sb3.append(e);
                    C1484260ocP.LIZIZ("PreviewCompanionPermissionContext", StringBuilderCache.release(sb3), false);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansCountDialog(Context context, PreviewCompanionPermissionContext permissionContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionContext, "permissionContext");
        this.permissionContext = permissionContext;
        this.tag = "FansCountDialog";
    }
}
