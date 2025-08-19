package com.bytedance.android.livesdk.interactivity.roomintro.view;

import O.O;
import X.C0C1Y;
import X.C0WEG;
import X.C0WEI;
import X.C0WEJ;
import X.C1442510nX4;
import X.C1597000rYF;
import X.C1615660s2L;
import X.C1615680s2N;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C268420AXd;
import X.C635470OpS;
import X.C920250Zwi;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1442760nXT;
import X.InterfaceC1604770rkm;
import X.InterfaceC918970Zue;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.BroadcastSecurityApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.RoomIntroApi;
import com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RoomIntroDialog extends LiveDialogFragment {
    public static final Companion Companion = new Companion();
    public static final String IMAGE_DEMO_URL = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_broadcast_image_room_intro_demo.png";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public View addButton;
    public C268420AXd data;
    public String introContent;
    public boolean isTemplate;
    public C920250Zwi params;
    public List<RoomIntroLabel> selectableLabels;
    public List<RoomIntroLabel> selectedLabels;

    @JvmStatic
    public static final void requestOpen(FragmentActivity fragmentActivity, C920250Zwi c920250Zwi) {
        Companion.getClass();
        Companion.LIZ(fragmentActivity, c920250Zwi);
    }

    public final int getMaxLength() {
        return 69;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public RoomIntroDialog() {
        setNoTitleAndCancelOutside(true);
        this.selectedLabels = new ArrayList();
        this.selectableLabels = new ArrayList();
        this.isTemplate = true;
    }

    public final void logTagAddSuccess() {
        String strLIZ;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C920250Zwi c920250Zwi = this.params;
        if (c920250Zwi != null) {
            strLIZ = c920250Zwi.LIZ();
        } else {
            strLIZ = null;
        }
        linkedHashMap.put("anchor_id", String.valueOf(strLIZ));
        C920250Zwi c920250Zwi2 = this.params;
        if (c920250Zwi2 != null) {
            if (c920250Zwi2.LIZ == null) {
                str = "live_start";
            } else {
                str = "live_room";
            }
        } else {
            str = "";
        }
        linkedHashMap.put("request_page", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_room_detail_tag_add_success", linkedHashMap, new Object[0]);
    }

    public final void logTagDelete() {
        String strLIZ;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C920250Zwi c920250Zwi = this.params;
        if (c920250Zwi != null) {
            strLIZ = c920250Zwi.LIZ();
        } else {
            strLIZ = null;
        }
        linkedHashMap.put("anchor_id", String.valueOf(strLIZ));
        C920250Zwi c920250Zwi2 = this.params;
        if (c920250Zwi2 != null) {
            if (c920250Zwi2.LIZ == null) {
                str = "live_start";
            } else {
                str = "live_room";
            }
        } else {
            str = "";
        }
        linkedHashMap.put("request_page", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_room_detail_tag_delete", linkedHashMap, new Object[0]);
    }

    private final void tryFetchLabelResource() {
        String imageFilePath;
        InterfaceC1604770rkm interfaceC1604770rkm;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.selectableLabels.iterator();
        while (it.hasNext()) {
            String labelIconForAnchorPickerDialog = ((RoomIntroLabel) it.next()).getLabelIconForAnchorPickerDialog();
            if (labelIconForAnchorPickerDialog != null && !TextUtils.isEmpty(labelIconForAnchorPickerDialog)) {
                arrayList.add(labelIconForAnchorPickerDialog);
            }
        }
        Iterator<T> it2 = this.selectedLabels.iterator();
        while (it2.hasNext()) {
            String labelIconForAnchorPickerDialog2 = ((RoomIntroLabel) it2.next()).getLabelIconForAnchorPickerDialog();
            if (labelIconForAnchorPickerDialog2 != null && !TextUtils.isEmpty(labelIconForAnchorPickerDialog2)) {
                arrayList.add(labelIconForAnchorPickerDialog2);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            String str = (String) it3.next();
            InterfaceC1604770rkm interfaceC1604770rkm2 = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class);
            if (interfaceC1604770rkm2 != null) {
                imageFilePath = interfaceC1604770rkm2.getImageFilePath(str);
            } else {
                imageFilePath = null;
            }
            if (TextUtils.isEmpty(imageFilePath) && (interfaceC1604770rkm = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class)) != null) {
                interfaceC1604770rkm.LJJLIIIJJIZ(str);
            }
        }
    }

    public final void insertAddButton() {
        if (this.addButton == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d418e, (ViewGroup) _$_findCachedViewById(R.id.zz6), false);
            this.addButton = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 786));
            }
        }
        View view = this.addButton;
        if (view == null || view.getParent() == null) {
            ((ViewGroup) _$_findCachedViewById(R.id.zz6)).addView(this.addButton);
            logTagAdd("show");
        }
    }

    public final void logUpdate() {
        String strLIZ;
        String str;
        C920250Zwi c920250Zwi = this.params;
        if (c920250Zwi != null) {
            Intrinsics.checkNotNull(c920250Zwi);
            if (c920250Zwi.LIZ == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C920250Zwi c920250Zwi2 = this.params;
                if (c920250Zwi2 != null) {
                    strLIZ = c920250Zwi2.LIZ();
                } else {
                    strLIZ = null;
                }
                linkedHashMap.put("anchor_id", String.valueOf(strLIZ));
                C920250Zwi c920250Zwi3 = this.params;
                if (c920250Zwi3 != null) {
                    if (c920250Zwi3.LIZ == null) {
                        str = "live_start";
                    } else {
                        str = "live_room";
                    }
                } else {
                    str = "";
                }
                linkedHashMap.put("request_page", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_room_detail_revise_success", linkedHashMap, new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.text.SpannableString] */
    public final void showPicker() {
        ?? Release;
        C0WEJ c0wej = new C0WEJ();
        c0wej.LIZ = "添加标签";
        c0wej.LIZIZ = "取消";
        c0wej.LIZJ = "展示";
        ArrayList arrayList = new ArrayList();
        for (RoomIntroLabel roomIntroLabel : this.selectableLabels) {
            String str = roomIntroLabel.typeName;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = roomIntroLabel.labelText;
            if (str3 != null) {
                str2 = str3;
            }
            Bitmap iconBitmap = getIconBitmap(roomIntroLabel);
            if (iconBitmap != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("： $ ");
                sb.append(str2);
                Release = new SpannableString(StringBuilderCache.release(sb));
                int length = str.length() + 2;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(iconBitmap);
                bitmapDrawable.setBounds(0, 0, C1621630sBy.LIZJ(14.0f), C1621630sBy.LIZJ(14.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(Release, new C1597000rYF(bitmapDrawable), length, length + 1, 33);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append((char) 65306);
                sb2.append(str2);
                Release = StringBuilderCache.release(sb2);
            }
            arrayList.add(Release);
        }
        c0wej.LJ = CollectionsKt__CollectionsJVMKt.listOf(arrayList);
        c0wej.LIZLLL = new C0WEG() { // from class: X.0nWw
            @Override // X.C0WEG
            public final void LIZ(List<Integer> selectedIndex) {
                Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
            }

            @Override // X.C0WEG
            public final void LIZJ(List<Integer> selectedIndex) {
                Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
            }

            @Override // X.C0WEG
            public final void LIZLLL(List selectedIndex) {
                Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
            }

            @Override // X.C0WEG
            public final void LIZIZ(List<Integer> selectedIndex) {
                Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
                int iIntValue = selectedIndex.get(0).intValue();
                if (iIntValue >= 0 && iIntValue < this.LIZ.selectableLabels.size()) {
                    RoomIntroLabel roomIntroLabel2 = this.LIZ.selectableLabels.get(iIntValue);
                    this.LIZ.selectedLabels.add(roomIntroLabel2);
                    ((ViewGroup) this.LIZ._$_findCachedViewById(R.id.zz6)).addView(this.LIZ.obtainTagView(roomIntroLabel2), Math.max(0, ((ViewGroup) this.LIZ._$_findCachedViewById(R.id.zz6)).getChildCount() - 1));
                    this.LIZ.selectableLabels.remove(roomIntroLabel2);
                    if (this.LIZ.selectableLabels.isEmpty()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LIZ._$_findCachedViewById(R.id.zz6), this.LIZ.addButton);
                    }
                    this.LIZ.logTagAddSuccess();
                }
            }
        };
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        new C0WEI(context, c0wej).LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InputMethodUtil.hideImm((EditText) _$_findCachedViewById(R.id.hik));
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void logTagAdd(String str) {
        String strLIZ;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", str);
        C920250Zwi c920250Zwi = this.params;
        if (c920250Zwi != null) {
            strLIZ = c920250Zwi.LIZ();
        } else {
            strLIZ = null;
        }
        linkedHashMap.put("anchor_id", String.valueOf(strLIZ));
        C920250Zwi c920250Zwi2 = this.params;
        if (c920250Zwi2 != null) {
            if (c920250Zwi2.LIZ == null) {
                str2 = "live_start";
            } else {
                str2 = "live_room";
            }
        } else {
            str2 = "";
        }
        linkedHashMap.put("request_page", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_room_detail_tag_add", linkedHashMap, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public final void switchView(boolean z) {
        if (z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.odf);
            if (view_$_findCachedViewById != null) {
                UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.obm);
            if (view_$_findCachedViewById2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById2);
                return;
            }
            return;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.odf);
        if (view_$_findCachedViewById3 != null) {
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById3);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.obm);
        if (view_$_findCachedViewById4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById4);
    }

    private final Bitmap getIconBitmap(RoomIntroLabel roomIntroLabel) {
        String imageFilePath;
        String labelIconForAnchorPickerDialog = roomIntroLabel.getLabelIconForAnchorPickerDialog();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
        if (labelIconForAnchorPickerDialog == null || TextUtils.isEmpty(labelIconForAnchorPickerDialog)) {
            return null;
        }
        InterfaceC1604770rkm interfaceC1604770rkm = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class);
        if (interfaceC1604770rkm != null) {
            imageFilePath = interfaceC1604770rkm.getImageFilePath(labelIconForAnchorPickerDialog);
        } else {
            imageFilePath = null;
        }
        if (TextUtils.isEmpty(imageFilePath)) {
            return null;
        }
        try {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageFilePath);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.roo8.v.roo12", "gicbit", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog", O.C("getIconBitmap error, msg is ", e.getMessage()));
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        }
    }

    public final void ignoreCorrectionText(String str) {
        if (str != null && str.length() != 0) {
            ((BroadcastSecurityApi) LiveClient.get().getService(BroadcastSecurityApi.class)).ignoreCorrection(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(311), 515), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(312), 515), new Action() { // from class: X.0nXD
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    public final void logSwitch(boolean z) {
        String str;
        String strLIZ;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        linkedHashMap.put("status", str);
        C920250Zwi c920250Zwi = this.params;
        if (c920250Zwi != null) {
            strLIZ = c920250Zwi.LIZ();
        } else {
            strLIZ = null;
        }
        linkedHashMap.put("anchor_id", String.valueOf(strLIZ));
        C920250Zwi c920250Zwi2 = this.params;
        if (c920250Zwi2 != null) {
            if (c920250Zwi2.LIZ == null) {
                str2 = "live_start";
            } else {
                str2 = "live_room";
            }
        } else {
            str2 = "";
        }
        linkedHashMap.put("request_page", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_room_detail_setting_status", linkedHashMap, new Object[0]);
    }

    public final View obtainTagView(RoomIntroLabel roomIntroLabel) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d418d, (ViewGroup) _$_findCachedViewById(R.id.zz6), false);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.text);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.close);
        String str = roomIntroLabel.labelText;
        if (str != null) {
            textView.setText(str);
        }
        String labelIconForAnchorSettingDialog = roomIntroLabel.getLabelIconForAnchorSettingDialog();
        if (!TextUtils.isEmpty(labelIconForAnchorSettingDialog)) {
            Intrinsics.checkNotNull(imageView);
            UtilityKotlinExtentionsKt.LJIL(imageView);
            ImageModel imageModel = new ImageModel();
            Intrinsics.checkNotNull(labelIconForAnchorSettingDialog);
            imageModel.setUrls(CollectionsKt__CollectionsKt.mutableListOf(labelIconForAnchorSettingDialog));
            ImageUtil.LJ(imageView, imageModel, 0);
        } else {
            Intrinsics.checkNotNull(imageView);
            UtilityKotlinExtentionsKt.LJIJI(imageView);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS4S0300000_2(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, roomIntroLabel, 21));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void textCorrection(EditText editText) {
        Editable text = editText.getText();
        if (text != null && text.length() != 0) {
            ((BroadcastSecurityApi) LiveClient.get().getService(BroadcastSecurityApi.class)).textCorrection(editText.getText().toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1136), 515), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(313), 515), new Action() { // from class: X.0nXE
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    private final void bindData(C268420AXd data) {
        List<RoomIntroLabel> arrayList;
        List<RoomIntroLabel> arrayList2;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(data, "data");
        List<RoomIntroLabel> listLJIIIIZZ = data.LJIIIIZZ();
        if (listLJIIIIZZ == null || !(!listLJIIIIZZ.isEmpty()) || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJIIIIZZ)) == null) {
            arrayList = new ArrayList<>();
        }
        this.selectedLabels = arrayList;
        List<RoomIntroLabel> listLJII = data.LJII();
        if (listLJII == null || !(!listLJII.isEmpty()) || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJII)) == null) {
            arrayList2 = new ArrayList<>();
        }
        this.selectableLabels = arrayList2;
        String strLJ = data.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        this.introContent = strLJ;
        Boolean boolLJIIJJI = data.LJIIJJI();
        if (boolLJIIJJI != null) {
            zBooleanValue = boolLJIIJJI.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.isTemplate = zBooleanValue;
        if (data.LJIIJ() == ((CompoundButton) _$_findCachedViewById(R.id.zny)).isChecked()) {
            switchView(data.LJIIJ());
        } else {
            ((SwitchCompat) _$_findCachedViewById(R.id.zny)).setChecked(data.LJIIJ());
        }
        Iterator<T> it = this.selectedLabels.iterator();
        while (it.hasNext()) {
            ((ViewGroup) _$_findCachedViewById(R.id.zz6)).addView(obtainTagView((RoomIntroLabel) it.next()));
        }
        if (!this.selectableLabels.isEmpty()) {
            insertAddButton();
        }
        String str = String.format("%s <img src=place_holder>", Arrays.copyOf(new Object[]{this.introContent}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ((TextView) _$_findCachedViewById(R.id.text_view)).setText(Html.fromHtml(str, new Html.ImageGetter() { // from class: X.0nX2
            @Override // android.text.Html.ImageGetter
            public final Drawable getDrawable(String str2) throws Resources.NotFoundException {
                Drawable drawable = this.LIZ.getResources().getDrawable(R.drawable.__res_0x7f0865f3);
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                return drawable;
            }
        }, null));
        tryFetchLabelResource();
    }

    public static final class Companion {
        @JvmStatic
        public static void LIZ(FragmentActivity activity, C920250Zwi params) {
            Long lValueOf;
            InterfaceC918970Zue interfaceC918970Zue;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(params, "params");
            RoomIntroApi roomIntroApi = (RoomIntroApi) LiveClient.get().getService(RoomIntroApi.class);
            Room room = params.LIZ;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            Observable<C941030aUE<C268420AXd>> roomIntro = roomIntroApi.getRoomIntro(lValueOf, params.LIZJ(), params.LIZIZ());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = roomIntro.compose(new C945080aal());
            if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LJ(activity))) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(activity, params, 143), 515), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(activity, 1135), 515));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v0__res_0x7f0a901a);
        if (textView != null) {
            DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS833S0100000_2(textView, 117));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.zny), new CompoundButton.OnCheckedChangeListener() { // from class: X.0nX3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.switchView(z);
                if (!z) {
                    RoomIntroDialog roomIntroDialog = this.a;
                    roomIntroDialog.updateRoomIntro(false, roomIntroDialog.selectedLabels, null);
                }
                this.a.logSwitch(z);
            }
        });
        ImageUtil.LJIIL((ImageView) _$_findCachedViewById(R.id._08__res_0x7f0ab104), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getAvatarThumb());
        ImageLoadListenerAdapter imageLoadListenerAdapter = new ImageLoadListenerAdapter() { // from class: X.05fT
            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                this.LIZ._$_findCachedViewById(R.id.image_view).setMinimumHeight((i2 * (C1621630sBy.LJJI() - (C1621630sBy.LIZJ(16.0f) * 2))) / i);
                this.LIZ._$_findCachedViewById(R.id.image_view).setClickable(false);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.image_view), new ACListenerS19S0200000_6(this, imageLoadListenerAdapter, 44));
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
        c1615680s2NLJIIJJI.LJII(IMAGE_DEMO_URL);
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.FIT_CENTER);
        String strLIZ = null;
        c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, imageLoadListenerAdapter, false);
        c1615680s2NLJIIJJI.LJIIIIZZ(R.drawable.__res_0x7f086615);
        c1615680s2NLJIIJJI.LJFF((ImageView) _$_findCachedViewById(R.id.image_view));
        if (C1442510nX4.LIZ.getValue().booleanValue()) {
            ((TextCorrectionEditText) _$_findCachedViewById(R.id.hik)).setListener(new InterfaceC1442760nXT() { // from class: X.0nX5
                @Override // X.InterfaceC1442760nXT
                public final void ignoreCorrection(String errorWord) {
                    Intrinsics.checkNotNullParameter(errorWord, "errorWord");
                    this.LIZ.ignoreCorrectionText(errorWord);
                }
            });
            ((TextCorrectionEditText) _$_findCachedViewById(R.id.hik)).setPopDown(false);
            ((TextCorrectionEditText) _$_findCachedViewById(R.id.hik)).setAdjustSize(true);
            TextCorrectionEditText textCorrectionEditText = (TextCorrectionEditText) _$_findCachedViewById(R.id.hik);
            C920250Zwi c920250Zwi = this.params;
            if (c920250Zwi != null) {
                strLIZJ = c920250Zwi.LIZJ();
            } else {
                strLIZJ = null;
            }
            textCorrectionEditText.setLiveType(strLIZJ);
            TextCorrectionEditText textCorrectionEditText2 = (TextCorrectionEditText) _$_findCachedViewById(R.id.hik);
            C920250Zwi c920250Zwi2 = this.params;
            if (c920250Zwi2 != null) {
                strLIZ = c920250Zwi2.LIZ();
            }
            textCorrectionEditText2.setCurrentUserId(strLIZ);
            ((TextView) _$_findCachedViewById(R.id.hik)).addTextChangedListener(new TextWatcher() { // from class: X.0nX1
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (((TextCorrectionEditText) this.a._$_findCachedViewById(R.id.hik)).getAutomaticChanged()) {
                        ((TextCorrectionEditText) this.a._$_findCachedViewById(R.id.hik)).setAutomaticChanged(false);
                    } else {
                        RoomIntroDialog roomIntroDialog = this.a;
                        roomIntroDialog.textCorrection((EditText) roomIntroDialog._$_findCachedViewById(R.id.hik));
                    }
                }
            });
        }
        ((TextView) _$_findCachedViewById(R.id.hik)).addTextChangedListener(new TextWatcher() { // from class: X.05Le
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int maxLength = this.a.getMaxLength();
                if (charSequence != null && charSequence.length() != 0 && charSequence.length() > maxLength) {
                    Intrinsics.checkNotNull(charSequence, "null cannot be cast to non-null type android.text.Editable");
                    Editable editable = (Editable) charSequence;
                    editable.delete(maxLength, editable.length());
                    Context context = this.a.getContext();
                    if (context != null && context.getResources() != null) {
                        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.a.getContext(), R.string.__res_0x7f11a48b, 0, false, false, 28, (Object) null);
                    }
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id.hik)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0nX7
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                    return true;
                }
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.text_view), new ACListenerS40S0100000_2(this, 787));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.blr), new ACListenerS40S0100000_2(this, 788));
        C268420AXd c268420AXd = this.data;
        if (c268420AXd != null) {
            bindData(c268420AXd);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3aa0, viewGroup, false);
    }

    private final void updateRoomIntroOnDismiss(boolean z, List<RoomIntroLabel> list, String str) {
        String json;
        Long lValueOf;
        String strLIZJ;
        Room room;
        C0C1Y selfDisciplineService;
        IInteractService iInteractService;
        C0C1Y selfDisciplineService2;
        int length;
        if (z && StringUtils.isEmpty(str)) {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            ActivityUtil.LIZ.getClass();
            UIToastUtil.showTextToast$default(uIToastUtil, (Context) ActivityUtil.LIZLLL(), R.string.__res_0x7f11a48a, 0, true, false, 16, (Object) null);
            return;
        }
        if (C635470OpS.LIZ.getValue().booleanValue()) {
            int maxLength = getMaxLength();
            if (z) {
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                if (length > maxLength) {
                    UIToastUtil uIToastUtil2 = UIToastUtil.LIZ;
                    ActivityUtil.LIZ.getClass();
                    UIToastUtil.showTextToast$default(uIToastUtil2, (Context) ActivityUtil.LIZLLL(), R.string.__res_0x7f11a48b, 0, true, false, 16, (Object) null);
                    return;
                }
            }
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (selfDisciplineService = iInteractService2.getSelfDisciplineService()) != null && selfDisciplineService.isSelfDisciplineOn() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (selfDisciplineService2 = iInteractService.getSelfDisciplineService()) != null) {
            selfDisciplineService2.logUpdateRoomIntro(str);
        }
        InputMethodUtil.hideImm((EditText) _$_findCachedViewById(R.id.hik));
        Long lLIZIZ = null;
        try {
            json = GsonHelper.get().toJson(list);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.roo8.v.roo12", "uroint12odis", "java/lang/Exception", ProfileManager.VERSION);
            json = null;
        }
        RoomIntroApi roomIntroApi = (RoomIntroApi) LiveClient.get().getService(RoomIntroApi.class);
        C920250Zwi c920250Zwi = this.params;
        if (c920250Zwi != null && (room = c920250Zwi.LIZ) != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        C920250Zwi c920250Zwi2 = this.params;
        if (c920250Zwi2 != null) {
            strLIZJ = c920250Zwi2.LIZJ();
        } else {
            strLIZJ = null;
        }
        C920250Zwi c920250Zwi3 = this.params;
        if (c920250Zwi3 != null) {
            lLIZIZ = c920250Zwi3.LIZIZ();
        }
        Observable<C941030aUE<C268420AXd>> observableUpdateRoomIntro = roomIntroApi.updateRoomIntro(lValueOf, z, "", str, strLIZJ, lLIZIZ, json, null, null, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<R> observableCompose = observableUpdateRoomIntro.compose(new C945080aal());
        if (observableCompose != 0) {
            observableCompose.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(z, this, 18), 515), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(314), 515));
        }
    }

    public final void updateRoomIntro(boolean z, List<RoomIntroLabel> list, String str) {
        String json;
        Long lValueOf;
        String strLIZJ;
        InterfaceC918970Zue interfaceC918970Zue;
        Room room;
        C0C1Y selfDisciplineService;
        IInteractService iInteractService;
        C0C1Y selfDisciplineService2;
        Integer numValueOf;
        if (z && StringUtils.isEmpty(str)) {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) getActivity(), R.string.__res_0x7f11a48a, 0, true, false, 16, (Object) null);
            return;
        }
        Long lLIZIZ = null;
        if (C635470OpS.LIZ.getValue().booleanValue()) {
            int maxLength = getMaxLength();
            if (z) {
                if (str != null) {
                    numValueOf = Integer.valueOf(str.length());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > maxLength) {
                    UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) getActivity(), R.string.__res_0x7f11a48b, 0, true, false, 16, (Object) null);
                    return;
                }
            }
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (selfDisciplineService = iInteractService2.getSelfDisciplineService()) != null && selfDisciplineService.isSelfDisciplineOn() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (selfDisciplineService2 = iInteractService.getSelfDisciplineService()) != null) {
            selfDisciplineService2.logUpdateRoomIntro(str);
        }
        InputMethodUtil.hideImm((EditText) _$_findCachedViewById(R.id.hik));
        try {
            json = GsonHelper.get().toJson(list);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.roo8.v.roo12", "uroint12", "java/lang/Exception", ProfileManager.VERSION);
            json = null;
        }
        RoomIntroApi roomIntroApi = (RoomIntroApi) LiveClient.get().getService(RoomIntroApi.class);
        C920250Zwi c920250Zwi = this.params;
        if (c920250Zwi != null && (room = c920250Zwi.LIZ) != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        C920250Zwi c920250Zwi2 = this.params;
        if (c920250Zwi2 != null) {
            strLIZJ = c920250Zwi2.LIZJ();
        } else {
            strLIZJ = null;
        }
        C920250Zwi c920250Zwi3 = this.params;
        if (c920250Zwi3 != null) {
            lLIZIZ = c920250Zwi3.LIZIZ();
        }
        Observable<C941030aUE<C268420AXd>> observableUpdateRoomIntro = roomIntroApi.updateRoomIntro(lValueOf, z, "", str, strLIZJ, lLIZIZ, json, null, null, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<R> observableCompose = observableUpdateRoomIntro.compose(new C945080aal());
        if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LIZLLL(this))) != null) {
            interfaceC918970Zue.LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(z, this, 17), 515), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1137), 515));
        }
    }
}
