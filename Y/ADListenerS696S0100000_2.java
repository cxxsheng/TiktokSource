package Y;

import X.C053N;
import X.C053P;
import X.C05DI;
import X.C1041930d6y;
import X.C1444670naY;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C19273910Lu;
import X.C2192441AkZ;
import X.C2359291HGy;
import X.C289910BHu;
import X.C855710Xao;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.props.CouponListDialog;
import com.bytedance.android.live.broadcast.widget.PreviewAddPoiWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentMoreActionDialog;
import com.bytedance.android.shopping.commentv3.view.SheetPanelDialog;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.dsp.guide.LeadToMyMusicGuideDialog;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.IMLeaveInfoDialog;
import com.ss.android.ugc.aweme.im.b2c.dialog.B2CMarkConversationDialog;
import com.ss.android.ugc.aweme.im.b2c.dialog.B2CModeGuideDialog;
import com.ss.android.ugc.aweme.im.b2c.dialog.B2CModelSwitchDialog;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment;
import com.ss.android.ugc.aweme.profile.ui.widget.SetNicknameDialog;
import com.ss.android.ugc.aweme.scanredirect.LifeServiceScanAlertDialog;
import com.ss.android.ugc.aweme.setting.ui.ShowC2PreviewEntrySettingDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ADListenerS696S0100000_2 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
            case 11:
                onDismiss$11(this, dialogInterface);
                break;
            case 12:
                onDismiss$12(this, dialogInterface);
                break;
            case 13:
                onDismiss$13(this, dialogInterface);
                break;
            case 14:
                onDismiss$14(this, dialogInterface);
                break;
            case 15:
                onDismiss$15(this, dialogInterface);
                break;
            case 16:
                onDismiss$16(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onDismiss$17(this, dialogInterface);
                break;
            case 18:
                onDismiss$18(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$13(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        ((BaseSelectModelViewFragment) aDListenerS696S0100000_2.l0).finish();
    }

    public static final void onDismiss$14(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        ((C19273910Lu) aDListenerS696S0100000_2.l0).i = null;
    }

    public static final void onDismiss$18(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        ((LifeServiceScanAlertDialog) aDListenerS696S0100000_2.l0).finish();
    }

    public static final void onDismiss$6(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        ((C05DI) aDListenerS696S0100000_2.l0).onDismiss();
    }

    public static final void onDismiss$7(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        ((C05DI) aDListenerS696S0100000_2.l0).onDismiss();
    }

    public ADListenerS696S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$15(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        ((SetNicknameDialog) aDListenerS696S0100000_2.l0).userPresenter.bindView(null);
    }

    public static final void onDismiss$2(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        CommentMoreActionDialog commentMoreActionDialog = (CommentMoreActionDialog) aDListenerS696S0100000_2.l0;
        if (commentMoreActionDialog.closeReason == CommentMoreActionDialog.CloseReason.CLICK_ACTION) {
            return;
        }
        commentMoreActionDialog.monitorPanelClose();
    }

    public static final void onDismiss$3(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        SheetPanelDialog sheetPanelDialog = (SheetPanelDialog) aDListenerS696S0100000_2.l0;
        if (sheetPanelDialog.closeReason == SheetPanelDialog.CloseReason.CLICK_ACTION) {
            return;
        }
        sheetPanelDialog.monitorPanelClose();
    }

    public static final void onDismiss$5(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        ((C1041930d6y) aDListenerS696S0100000_2.l0).h2("close");
    }

    public static final void onDismiss$9(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        KeyboardUtil.INSTANCE.LIZIZ(((IMLeaveInfoDialog) aDListenerS696S0100000_2.l0).getWindow());
    }

    public static final void onDismiss$10(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        if (!((B2CMarkConversationDialog) aDListenerS696S0100000_2.l0).closeFromOp) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("button_name", "关闭");
            C1866710yZG.LJFF("im_chat_tagLayer_comBtn_mc", c1849320y7D.builder());
        }
    }

    public static final void onDismiss$12(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        if (!((B2CModelSwitchDialog) aDListenerS696S0100000_2.l0).closeFromOp) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("button_name", "关闭");
            C1866710yZG.LJFF("im_list_evChangeLayer_comBtn_mc", c1849320y7D.builder());
        }
    }

    public static final void onDismiss$16(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        String str;
        if (((ShowC2PreviewEntrySettingDialog) aDListenerS696S0100000_2.l0).enableShowC2PreviewEntry) {
            str = "preview_mode";
        } else {
            str = "refresh";
        }
        EventBusWrapper.post(new C855710Xao(str));
    }

    public static final void onDismiss$17(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        TextView textView;
        C053P c053p;
        C053N c053n = (C053N) aDListenerS696S0100000_2.l0;
        boolean z = c053n.LJFF;
        if (!z && (textView = c053n.LJII) != null && (c053p = c053n.LIZIZ) != null) {
            c053p.LIZ(textView, z);
        }
    }

    public static final void onDismiss$4(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        final BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic = (BaseSmsLoginInputSmsLogic) aDListenerS696S0100000_2.l0;
        ViewGroup viewGroup = baseSmsLoginInputSmsLogic.M;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.05ff
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText = baseSmsLoginInputSmsLogic.f8429O;
                    if (editText != null) {
                        editText.requestFocus();
                    }
                    KeyboardUtils.openKeyboardImplicit(baseSmsLoginInputSmsLogic.f8429O);
                }
            }, 100L);
        }
    }

    public static final void onDismiss$8(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        LeadToMyMusicGuideDialog leadToMyMusicGuideDialog = (LeadToMyMusicGuideDialog) aDListenerS696S0100000_2.l0;
        String str = leadToMyMusicGuideDialog.enterFrom;
        if (str == null) {
            str = "";
        }
        C2192441AkZ.LIZJ(str, leadToMyMusicGuideDialog.mTutorialType, leadToMyMusicGuideDialog.mCompleteMethod);
        ((LeadToMyMusicGuideDialog) aDListenerS696S0100000_2.l0).getClass();
    }

    public static final void onDismiss$11(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        if (!((B2CModeGuideDialog) aDListenerS696S0100000_2.l0).closeFromOp) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("button_name", "关闭");
            C1866710yZG.LJFF("im_list_evLeadLayer_comBtn_mc", c1849320y7D.builder());
        }
        EventBusWrapper.post(new Object() { // from class: X.05IP
        });
    }

    public static final void onDismiss$0(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        CouponListDialog couponListDialog = (CouponListDialog) aDListenerS696S0100000_2.l0;
        if (!couponListDialog.hasClickConfirm) {
            int i = couponListDialog.originalPosition;
            if (i == couponListDialog.selectPosition) {
                if (i != -1) {
                    couponListDialog.dataList.get(i).e = Boolean.TRUE;
                    return;
                }
            } else if (i != -1) {
                couponListDialog.dataList.get(i).e = Boolean.TRUE;
            }
            CouponListDialog couponListDialog2 = (CouponListDialog) aDListenerS696S0100000_2.l0;
            int i2 = couponListDialog2.selectPosition;
            if (i2 == -1) {
                return;
            }
            couponListDialog2.dataList.get(i2).e = Boolean.FALSE;
        }
    }

    public static final void onDismiss$1(ADListenerS696S0100000_2 aDListenerS696S0100000_2, DialogInterface dialogInterface) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String cityName = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getLivePoiName();
        String str = (String) ((PreviewAddPoiWidget) aDListenerS696S0100000_2.l0).p.getValue();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_POI_ADD_STATE;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        if (cityName != null && cityName.length() != 0) {
            Intrinsics.checkNotNullParameter(cityName, "cityName");
            C2359291HGy.LIZLLL().sendLog("livesdk_poi_add", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", C1444670naY.LIZ()), TuplesKt.to("point", cityName), TuplesKt.to("event_page", "live_take_page")), new Object[0]);
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        } else {
            cityName = str;
        }
        View view = ((PreviewAddPoiWidget) aDListenerS696S0100000_2.l0).contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t_q);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(cityName);
        }
    }
}
