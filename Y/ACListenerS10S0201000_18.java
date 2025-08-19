package Y;

import X.C0U4D;
import X.C0U4F;
import X.C0XNL;
import X.C2249061Cth;
import X.C747560TDz;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareOption;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.PublishDeclareItem;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ACListenerS10S0201000_18 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$1(ACListenerS10S0201000_18 aCListenerS10S0201000_18, View view) {
        ((C0U4D) aCListenerS10S0201000_18.l0).LLLLIL(aCListenerS10S0201000_18.i2, (C0U4F) aCListenerS10S0201000_18.l1);
    }

    public static final void onClick$2(ACListenerS10S0201000_18 aCListenerS10S0201000_18, View view) {
        ((C0U4D) aCListenerS10S0201000_18.l0).LLLLIL(aCListenerS10S0201000_18.i2, (C0U4F) aCListenerS10S0201000_18.l1);
    }

    public static final void onClick$0(ACListenerS10S0201000_18 aCListenerS10S0201000_18, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS10S0201000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0201000_18.class.getName());
            LIZ$0(aCListenerS10S0201000_18, view);
        }
    }

    public static void LIZ$0(ACListenerS10S0201000_18 aCListenerS10S0201000_18, View view) throws JSONException {
        String simpleName;
        String url = ((PublishDeclareOption) aCListenerS10S0201000_18.l0).getUrl();
        if (url != null && url.length() != 0) {
            C2249061Cth.LIZLLL();
            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
            C747560TDz c747560TDz = (C747560TDz) aCListenerS10S0201000_18.l1;
            PublishDeclareOption item = (PublishDeclareOption) aCListenerS10S0201000_18.l0;
            int i = aCListenerS10S0201000_18.i2;
            c747560TDz.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(item.getUrl());
            sb.append("&creation_id=");
            sb.append(c747560TDz.a.getEditContextModel().getCreationId());
            sb.append("&choose_value=");
            sb.append(item.getChooseValue());
            sb.append("&choose_index=");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url is ==> ");
            sb2.append(strRelease);
            String msg = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(msg, "msg");
            c2249061Cth.LJIIIZ(strRelease);
        } else {
            PublishDeclareItem publishDeclareItem = ((C747560TDz) aCListenerS10S0201000_18.l1).a.getPublishModel().getPublishDeclareItem();
            if (publishDeclareItem != null) {
                publishDeclareItem.setSelectedIndex(aCListenerS10S0201000_18.i2);
            }
            PublishDeclareItem publishDeclareItem2 = ((C747560TDz) aCListenerS10S0201000_18.l1).a.getPublishModel().getPublishDeclareItem();
            if (publishDeclareItem2 != null) {
                publishDeclareItem2.setText(((PublishDeclareOption) aCListenerS10S0201000_18.l0).getText());
            }
            PublishDeclareItem publishDeclareItem3 = ((C747560TDz) aCListenerS10S0201000_18.l1).a.getPublishModel().getPublishDeclareItem();
            if (publishDeclareItem3 != null) {
                publishDeclareItem3.setChooseText(((PublishDeclareOption) aCListenerS10S0201000_18.l0).getText());
            }
            PublishDeclareItem publishDeclareItem4 = ((C747560TDz) aCListenerS10S0201000_18.l1).a.getPublishModel().getPublishDeclareItem();
            String str = "";
            if (publishDeclareItem4 != null) {
                String selectedIcon = ((PublishDeclareOption) aCListenerS10S0201000_18.l0).getSelectedIcon();
                if (selectedIcon == null) {
                    selectedIcon = "";
                }
                publishDeclareItem4.setChooseIcon(selectedIcon);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("choose_value", ((PublishDeclareOption) aCListenerS10S0201000_18.l0).getChooseValue());
            ((C747560TDz) aCListenerS10S0201000_18.l1).a.getPublishModel().setPublishDeclare(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Function2<? super String, ? super String, Unit> function2 = ((C747560TDz) aCListenerS10S0201000_18.l1).c;
            if (function2 != null) {
                String text = ((PublishDeclareOption) aCListenerS10S0201000_18.l0).getText();
                if (text == null) {
                    text = "";
                }
                String selectedIcon2 = ((PublishDeclareOption) aCListenerS10S0201000_18.l0).getSelectedIcon();
                if (selectedIcon2 != null) {
                    str = selectedIcon2;
                }
                function2.invoke(text, str);
            }
            ((C747560TDz) aCListenerS10S0201000_18.l1).notifyDataSetChanged();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS10S0201000_18.toString());
                sb3.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.UserAutonomyStatementDialog$PublishDeclareAdapter$onBindViewHolder$1$1", "com_ss_android_ugc_aweme_shortvideo_ui_UserAutonomyStatementDialog$PublishDeclareAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS10S0201000_18(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
