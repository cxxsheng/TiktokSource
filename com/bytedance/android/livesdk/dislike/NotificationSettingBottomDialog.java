package com.bytedance.android.livesdk.dislike;

import X.C1064703zG;
import X.C1416210mqe;
import X.C1438030nPq;
import X.C1438040nPr;
import X.C1438050nPs;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1892207Mn;
import X.C1892307Mo;
import X.C442650HHg;
import X.C671090QDw;
import X.InterfaceC1438060nPt;
import X.InterfaceC1787506sY;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class NotificationSettingBottomDialog extends LiveDialogFragment {
    public static final C1416210mqe Companion = new Object() { // from class: X.0mqe
    };
    public String authorId;
    public ImageModel avatar;
    public String enterFrom;
    public ActionsManager mActionsManager;
    public ImageView mDialogCancelView;
    public FrameLayout mNotificationSettingLayout;
    public TextView mNotificationSettingTitle;
    public View mTipLayout;
    public HSImageView mUserAvatar;
    public LinearLayout mUserInfo;
    public TextView mUserNickName;
    public String nickName;
    public InterfaceC1438060nPt pushActionCallBack;
    public Long status;
    public final List<C1892207Mn> mItemList = new ArrayList();
    public final float mUserInfoHeight = 44.0f;
    public final float mNotificationSettingLayoutHeight = 40.0f;

    public final String getAuchorId() {
        return this.authorId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Long getStatus() {
        return this.status;
    }

    public NotificationSettingBottomDialog() {
        setNoTitleAndCancelOutside(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled()) {
            dismiss();
        } else {
            if (C1606010rmm.LIZIZ.LJIIL().isLivePushOpen()) {
                return;
            }
            C1606010rmm.LIZIZ.LJIIL().updateLivePushOpen();
            ToastUtil.systemToast(getContext(), C1621630sBy.LJJIII(R.string.__res_0x7f11a7e6));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        WindowManager.LayoutParams attributes;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && getActivity() != null) {
            if (Intrinsics.areEqual(this.enterFrom, "setting") || Intrinsics.areEqual(this.enterFrom, "others_homepage")) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawableResource(android.R.color.transparent);
                }
                Window window2 = dialog.getWindow();
                if (window2 != null) {
                    attributes = window2.getAttributes();
                    if (attributes != null) {
                        attributes.dimAmount = 0.6f;
                    }
                } else {
                    attributes = null;
                }
                Window window3 = dialog.getWindow();
                if (window3 != null) {
                    window3.setAttributes(attributes);
                }
            }
        }
    }

    public final void setCallBack(InterfaceC1438060nPt interfaceC1438060nPt) {
        this.pushActionCallBack = interfaceC1438060nPt;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f061d4f)));
            window.setGravity(80);
            window.setLayout(-1, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
    }

    private final void addSettingItem(LinearLayout linearLayout) {
        String str;
        CharSequence text;
        ImageView imageView;
        for (C1892207Mn c1892207Mn : this.mItemList) {
            Context context = getContext();
            if (context != null) {
                C1064703zG c1064703zG = new C1064703zG(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1064703zG, new ACListenerS41S0100000_3(c1892207Mn, 178));
                C1892307Mo vo = c1892207Mn.LIZJ;
                Intrinsics.checkNotNullParameter(vo, "vo");
                ImageView imageView2 = c1064703zG.b;
                if (imageView2 != null) {
                    imageView2.setImageResource(vo.LIZ);
                }
                TextView textView = c1064703zG.a;
                if (textView != null) {
                    textView.setText(c1064703zG.getContext().getResources().getText(vo.LIZIZ));
                }
                if (vo.LIZJ && (imageView = c1064703zG.c) != null) {
                    imageView.setVisibility(0);
                }
                if (vo.LIZJ) {
                    str = "已选中";
                } else {
                    str = "未选中";
                }
                StringBuilder sb = StringBuilderCache.get();
                TextView textView2 = c1064703zG.a;
                if (textView2 != null) {
                    text = textView2.getText();
                } else {
                    text = null;
                }
                sb.append((Object) text);
                sb.append(' ');
                sb.append(str);
                c1064703zG.setContentDescription(StringBuilderCache.release(sb));
                linearLayout.addView(c1064703zG);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        boolean z;
        boolean z2;
        TextView textView;
        TextView textView2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1787506sY interfaceC1787506sY = new InterfaceC1787506sY() { // from class: X.0nDe
            @Override // X.InterfaceC1787506sY
            public final /* synthetic */ void LIZ() {
            }

            @Override // X.InterfaceC1787506sY
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC1787506sY
            public final /* synthetic */ void refreshData() {
            }

            @Override // X.InterfaceC1787506sY
            public final void dismiss() {
                this.dismiss();
            }

            @Override // X.InterfaceC1787506sY
            public final Context getContext() {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return context;
            }
        };
        Room room = null;
        String str = this.enterFrom;
        if (str == null) {
            str = "";
        }
        this.mActionsManager = new ActionsManager(interfaceC1787506sY, room, str, "", Boolean.FALSE, 32);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xxp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mUserInfo = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._31d_res_0x7f0ac2ae);
        this.mUserNickName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
        this.mUserAvatar = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_avatar);
        this.mDialogCancelView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xwo);
        this.mTipLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0lv_res_0x7f0aad43);
        this.mNotificationSettingTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sei);
        this.mNotificationSettingLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.seg);
        String str2 = this.enterFrom;
        boolean z3 = true;
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -326696768) {
                if (iHashCode != 809483594) {
                    if (iHashCode == 1985941072 && str2.equals("setting")) {
                        View view2 = this.mTipLayout;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        LinearLayout linearLayout2 = this.mUserInfo;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(0);
                        }
                        LinearLayout linearLayout3 = this.mUserInfo;
                        if (linearLayout3 != null && (layoutParams2 = linearLayout3.getLayoutParams()) != null) {
                            layoutParams2.height = (int) UIUtils.dip2Px(getContext(), this.mUserInfoHeight);
                        }
                        FrameLayout frameLayout = this.mNotificationSettingLayout;
                        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                            layoutParams.height = (int) UIUtils.dip2Px(getContext(), this.mNotificationSettingLayoutHeight);
                        }
                        TextView textView3 = this.mNotificationSettingTitle;
                        if (textView3 != null) {
                            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a7d5));
                        }
                    }
                } else if (str2.equals("others_homepage") && (textView2 = this.mNotificationSettingTitle) != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a7d5));
                }
            } else if (str2.equals("long_press")) {
                ImageView imageView = this.mDialogCancelView;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                TextView textView4 = this.mNotificationSettingTitle;
                if (textView4 != null) {
                    LayoutParamExtensionsKt.LJIIIZ(textView4, 1);
                }
                TextView textView5 = this.mNotificationSettingTitle;
                if (textView5 != null) {
                    LayoutParamExtensionsKt.LJIIL(textView5, 0);
                }
                TextView textView6 = this.mNotificationSettingTitle;
                if (textView6 != null) {
                    textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a7d2));
                }
            }
        }
        ImageView imageView2 = this.mDialogCancelView;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 669));
        }
        String str3 = this.nickName;
        if (str3 != null && (textView = this.mUserNickName) != null) {
            textView.setText(str3);
        }
        ImageModel imageModel = this.avatar;
        if (imageModel != null) {
            HSImageView hSImageView = this.mUserAvatar;
            if (C671090QDw.LIZ.getValue().booleanValue()) {
                ImageLoader.bindImage(hSImageView, imageModel, R.drawable.__res_0x7f086d28);
            } else {
                LiveImageUtils.LJIJJLI(hSImageView, imageModel, R.drawable.__res_0x7f086d28);
            }
        }
        List<C1892207Mn> list = this.mItemList;
        Long l = this.status;
        if (l != null && l.longValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        C1892307Mo c1892307Mo = new C1892307Mo(R.drawable.__res_0x7f086f7d, R.string.__res_0x7f11a7d3, z);
        ActionsManager actionsManager = this.mActionsManager;
        ActionsManager actionsManager2 = null;
        if (actionsManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionsManager");
            actionsManager = null;
        }
        C1438040nPr c1438040nPr = new C1438040nPr(actionsManager, this.authorId, this.pushActionCallBack);
        ItemType itemType = ItemType.LIVE_NOTIFICATION;
        list.add(new C1892207Mn(c1892307Mo, c1438040nPr, itemType));
        if (((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).isEnablePersonalRecommend()) {
            List<C1892207Mn> list2 = this.mItemList;
            Long l2 = this.status;
            if (l2 != null && l2.longValue() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1892307Mo c1892307Mo2 = new C1892307Mo(R.drawable.__res_0x7f086f7b, R.string.__res_0x7f11a7e0, z2);
            ActionsManager actionsManager3 = this.mActionsManager;
            if (actionsManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActionsManager");
                actionsManager3 = null;
            }
            list2.add(new C1892207Mn(c1892307Mo2, new C1438030nPq(actionsManager3, this.authorId, this.pushActionCallBack), itemType));
        }
        List<C1892207Mn> list3 = this.mItemList;
        Long l3 = this.status;
        if (l3 == null || l3.longValue() != 3) {
            z3 = false;
        }
        C1892307Mo c1892307Mo3 = new C1892307Mo(R.drawable.__res_0x7f086f7f, R.string.__res_0x7f11a7de, z3);
        ActionsManager actionsManager4 = this.mActionsManager;
        if (actionsManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionsManager");
        } else {
            actionsManager2 = actionsManager4;
        }
        list3.add(new C1892207Mn(c1892307Mo3, new C1438050nPs(actionsManager2, this.authorId, this.pushActionCallBack), itemType));
        addSettingItem(linearLayout);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a46, viewGroup, false);
    }
}
