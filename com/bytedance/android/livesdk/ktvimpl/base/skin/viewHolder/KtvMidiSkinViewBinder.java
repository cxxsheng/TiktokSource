package com.bytedance.android.livesdk.ktvimpl.base.skin.viewHolder;

import X.C0XF0;
import X.C1621630sBy;
import X.C659040PmN;
import X.C659090PmS;
import X.InterfaceC659110PmU;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.message.ChangeDressMode;
import com.bytedance.android.livesdkapi.depend.message.DressPageItemCommon;
import com.bytedance.android.livesdkapi.depend.message.GetDressPageListMode;
import com.bytedance.android.livesdkapi.depend.message.KTVDressType;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressPageItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvMidiSkinViewBinder extends C0XF0<C659090PmS, KtvMidiSkinViewHolder> {
    public final InterfaceC659110PmU b;
    public final C659040PmN c;

    public KtvMidiSkinViewBinder(InterfaceC659110PmU interfaceC659110PmU, C659040PmN reportWrapper) {
        Intrinsics.checkNotNullParameter(reportWrapper, "reportWrapper");
        this.b = interfaceC659110PmU;
        this.c = reportWrapper;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d91, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new KtvMidiSkinViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class KtvMidiSkinViewHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final Lazy b;
        public final Lazy c;
        public final Lazy d;
        public final /* synthetic */ KtvMidiSkinViewBinder e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KtvMidiSkinViewHolder(KtvMidiSkinViewBinder ktvMidiSkinViewBinder, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.e = ktvMidiSkinViewBinder;
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 391));
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 388));
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 389));
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 390));
        }
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C659090PmS c659090PmS) {
        IImageModel iImageModel;
        String str;
        final boolean z;
        int i;
        final String str2;
        final String str3;
        MidiSkinDressPageItem midiSkinDressPageItem;
        IImageModel iImageModel2;
        DressPageItemCommon dressPageItemCommon;
        DressPageItemCommon dressPageItemCommon2;
        DressPageItemCommon dressPageItemCommon3;
        DressPageItemCommon dressPageItemCommon4;
        IImageModel iImageModel3;
        String str4;
        DressPageItemCommon dressPageItemCommon5;
        DressPageItemCommon dressPageItemCommon6;
        final KtvMidiSkinViewHolder viewHolder2 = (KtvMidiSkinViewHolder) viewHolder;
        final C659090PmS data = c659090PmS;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        HSImageView hSImageView = (HSImageView) viewHolder2.a.getValue();
        final Boolean boolValueOf = null;
        MidiSkinDressPageItem midiSkinDressPageItem2 = data.LIZ;
        if (midiSkinDressPageItem2 != null) {
            iImageModel = midiSkinDressPageItem2.thumbnail;
        } else {
            iImageModel = null;
        }
        ImageLoader.LJFF(hSImageView, iImageModel);
        MidiSkinDressPageItem midiSkinDressPageItem3 = data.LIZ;
        if (midiSkinDressPageItem3 != null && (dressPageItemCommon6 = midiSkinDressPageItem3.common) != null) {
            str = dressPageItemCommon6.expireText;
        } else {
            str = null;
        }
        int i2 = 8;
        if (!TextUtils.isEmpty(str)) {
            View view = (View) viewHolder2.b.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView = (TextView) viewHolder2.b.getValue();
            if (textView != null) {
                MidiSkinDressPageItem midiSkinDressPageItem4 = data.LIZ;
                if (midiSkinDressPageItem4 != null && (dressPageItemCommon5 = midiSkinDressPageItem4.common) != null) {
                    str4 = dressPageItemCommon5.expireText;
                } else {
                    str4 = null;
                }
                textView.setText(str4);
            }
        } else {
            View view2 = (View) viewHolder2.b.getValue();
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        MidiSkinDressPageItem midiSkinDressPageItem5 = data.LIZ;
        if (midiSkinDressPageItem5 != null && midiSkinDressPageItem5.topRightImage != null) {
            ImageView imageView = (ImageView) viewHolder2.c.getValue();
            MidiSkinDressPageItem midiSkinDressPageItem6 = data.LIZ;
            if (midiSkinDressPageItem6 != null) {
                iImageModel3 = midiSkinDressPageItem6.topRightImage;
            } else {
                iImageModel3 = null;
            }
            ImageUtil.LJ(imageView, iImageModel3, 0);
            ImageView imageView2 = (ImageView) viewHolder2.c.getValue();
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else {
            ImageView imageView3 = (ImageView) viewHolder2.c.getValue();
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        View view3 = (View) viewHolder2.d.getValue();
        if (view3 != null) {
            MidiSkinDressPageItem midiSkinDressPageItem7 = data.LIZ;
            if (midiSkinDressPageItem7 == null || (dressPageItemCommon4 = midiSkinDressPageItem7.common) == null || !dressPageItemCommon4.isUnlocked) {
                i2 = 0;
            }
            view3.setVisibility(i2);
        }
        MidiSkinDressPageItem midiSkinDressPageItem8 = data.LIZ;
        if (midiSkinDressPageItem8 != null && (dressPageItemCommon3 = midiSkinDressPageItem8.common) != null && dressPageItemCommon3.isSelected) {
            z = true;
        } else {
            z = false;
        }
        View view4 = viewHolder2.itemView;
        if (z) {
            i = R.drawable.__res_0x7f08629a;
        } else {
            i = R.drawable.__res_0x7f086298;
        }
        view4.setBackgroundResource(i);
        Integer numValueOf = Integer.valueOf(data.LIZIZ);
        int value = GetDressPageListMode.LIST_MODE_FULL.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            View itemView = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LayoutParamExtensionsKt.LJIILIIL(itemView, C1621630sBy.LIZJ(8.0f));
            View itemView2 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            LayoutParamExtensionsKt.LJIILL(itemView2, C1621630sBy.LIZJ(156.0f));
            View itemView3 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
            LayoutParamExtensionsKt.LJIIJ(itemView3, C1621630sBy.LIZJ(70.0f));
        } else {
            View itemView4 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
            LayoutParamExtensionsKt.LJIILIIL(itemView4, C1621630sBy.LIZJ(16.0f));
            View itemView5 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView5, "itemView");
            LayoutParamExtensionsKt.LJIILL(itemView5, C1621630sBy.LIZJ(236.0f));
            View itemView6 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView6, "itemView");
            LayoutParamExtensionsKt.LJIIJ(itemView6, C1621630sBy.LIZJ(89.0f));
        }
        MidiSkinDressPageItem midiSkinDressPageItem9 = data.LIZ;
        if (midiSkinDressPageItem9 == null || (dressPageItemCommon2 = midiSkinDressPageItem9.common) == null || (str2 = dressPageItemCommon2.dressId) == null) {
            str2 = "";
        }
        MidiSkinDressPageItem midiSkinDressPageItem10 = data.LIZ;
        if (midiSkinDressPageItem10 != null && (dressPageItemCommon = midiSkinDressPageItem10.common) != null) {
            boolValueOf = Boolean.valueOf(dressPageItemCommon.isUnlocked);
        }
        MidiSkinDressPageItem midiSkinDressPageItem11 = data.LIZ;
        if (midiSkinDressPageItem11 != null && midiSkinDressPageItem11.topRightImage != null && (midiSkinDressPageItem = data.LIZ) != null && (iImageModel2 = midiSkinDressPageItem.topRightImage) != null && iImageModel2.isValid()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        View view5 = viewHolder2.itemView;
        final KtvMidiSkinViewBinder ktvMidiSkinViewBinder = viewHolder2.e;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new View.OnClickListener() { // from class: X.0PmQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                ViewEventTracker.onViewClick(view6);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view6);
                } else {
                    OperateMonitor.onClick(view6, ViewOnClickListenerC659070PmQ.class.getName());
                    LIZ(this, view6);
                }
            }

            public static void LIZ(ViewOnClickListenerC659070PmQ viewOnClickListenerC659070PmQ, View view6) {
                String str5;
                String str6;
                ChangeDressMode changeDressMode;
                int iIntValue;
                MidiSkinDressPageItem midiSkinDressPageItem12;
                DressPageItemCommon dressPageItemCommon7;
                MidiSkinDressPageItem midiSkinDressPageItemPd1;
                DressPageItemCommon dressPageItemCommon8;
                MidiSkinDressPageItem midiSkinDressPageItem13;
                Integer num;
                MidiSkinDressPageItem midiSkinDressPageItemPd12;
                DressPageItemCommon dressPageItemCommon9;
                String str7;
                String str8;
                String str9;
                MidiSkinDressPageItem midiSkinDressPageItem14;
                DressPageItemCommon dressPageItemCommon10;
                MidiSkinDressPageItem midiSkinDressPageItem15;
                DressPageItemCommon dressPageItemCommon11;
                viewOnClickListenerC659070PmQ.getClass();
                Boolean bool = boolValueOf;
                Boolean bool2 = Boolean.FALSE;
                String str10 = "0";
                if (Intrinsics.areEqual(bool, bool2)) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                KtvLoggerHelper.LJJJJI("", "", "midi", str5, str3, 32);
                String simpleName = null;
                if (Intrinsics.areEqual(boolValueOf, bool2)) {
                    C659090PmS c659090PmS2 = data;
                    if (c659090PmS2 != null && (midiSkinDressPageItem15 = c659090PmS2.LIZ) != null && (dressPageItemCommon11 = midiSkinDressPageItem15.common) != null) {
                        str7 = dressPageItemCommon11.schema;
                    } else {
                        str7 = null;
                    }
                    if (!TextUtils.isEmpty(str7)) {
                        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
                        Context context = viewHolder2.itemView.getContext();
                        C659090PmS c659090PmS3 = data;
                        if (c659090PmS3 != null && (midiSkinDressPageItem14 = c659090PmS3.LIZ) != null && (dressPageItemCommon10 = midiSkinDressPageItem14.common) != null) {
                            str9 = dressPageItemCommon10.schema;
                        } else {
                            str9 = null;
                        }
                        iBaseLiveActionHandler.handle(context, str9);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f119e2b);
                    }
                    if (!Intrinsics.areEqual(boolValueOf, bool2)) {
                        str10 = ProfileManager.VERSION;
                    }
                    String str11 = str3;
                    if (!TextUtils.isEmpty(str7)) {
                        str8 = "jump";
                    } else {
                        str8 = "unavailable";
                    }
                    KtvLoggerHelper.LJJJJIZL("", "", "midi", str10, str11, str8, str2);
                } else if (z) {
                    if (!Intrinsics.areEqual(boolValueOf, bool2)) {
                        str10 = ProfileManager.VERSION;
                    }
                    KtvLoggerHelper.LJJJJIZL("", "", "midi", str10, str3, "remain", str2);
                } else {
                    InterfaceC659110PmU interfaceC659110PmU = ktvMidiSkinViewBinder.b;
                    if (interfaceC659110PmU == null || (midiSkinDressPageItemPd12 = interfaceC659110PmU.pd1()) == null || (dressPageItemCommon9 = midiSkinDressPageItemPd12.common) == null || (str6 = dressPageItemCommon9.dressId) == null) {
                        str6 = "";
                    }
                    if (z) {
                        changeDressMode = ChangeDressMode.CHANGE_MODE_UNDRESS;
                    } else {
                        changeDressMode = ChangeDressMode.CHANGE_MODE_UPDATE;
                    }
                    int value2 = changeDressMode.getValue();
                    C659090PmS c659090PmS4 = data;
                    if (c659090PmS4 != null && (midiSkinDressPageItem13 = c659090PmS4.LIZ) != null && (num = midiSkinDressPageItem13.ownerDegree) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    InterfaceC659110PmU interfaceC659110PmU2 = ktvMidiSkinViewBinder.b;
                    if (interfaceC659110PmU2 != null) {
                        interfaceC659110PmU2.VA(KTVDressType.KTV_DRESS_TYPE_MIDI_SKIN.getValue(), value2, iIntValue, str6, str2);
                    }
                    if (value2 == ChangeDressMode.CHANGE_MODE_UPDATE.getValue()) {
                        InterfaceC659110PmU interfaceC659110PmU3 = ktvMidiSkinViewBinder.b;
                        if (interfaceC659110PmU3 != null && (midiSkinDressPageItemPd1 = interfaceC659110PmU3.pd1()) != null && (dressPageItemCommon8 = midiSkinDressPageItemPd1.common) != null) {
                            dressPageItemCommon8.isSelected = false;
                        }
                        C659090PmS c659090PmS5 = data;
                        if (c659090PmS5 != null && (midiSkinDressPageItem12 = c659090PmS5.LIZ) != null && (dressPageItemCommon7 = midiSkinDressPageItem12.common) != null) {
                            dressPageItemCommon7.isSelected = true;
                        }
                    }
                    if (!Intrinsics.areEqual(boolValueOf, bool2)) {
                        str10 = ProfileManager.VERSION;
                    }
                    KtvLoggerHelper.LJJJJIZL("", "", "midi", str10, str3, "use", str2);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC659070PmQ.toString());
                        sb.append(',');
                        if (view6 != null) {
                            simpleName = view6.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ski.vie6.KtvMidiSkinViewBinder$KtvMidiSkinViewHolder$bind$1", "com_bytedance_android_livesdk_ktvimpl_base_skin_viewHolder_KtvMidiSkinViewBinder$KtvMidiSkinViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C659040PmN c659040PmN = viewHolder2.e.c;
        c659040PmN.getClass();
        final List<String> list = c659040PmN.LIZ.get("midi");
        View view6 = viewHolder2.itemView;
        final KtvMidiSkinViewBinder ktvMidiSkinViewBinder2 = viewHolder2.e;
        final Boolean bool = boolValueOf;
        final String str5 = str3;
        TimonTransmit.android_view_View_post(view6, new Runnable() { // from class: X.0PmO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str6;
                String str7;
                if (viewHolder2.itemView.isShown() && (str6 = str2) != null && !StringsKt__StringsKt.isBlank(str6)) {
                    List<String> list2 = list;
                    if (list2 != null && list2.contains(str2)) {
                        return;
                    }
                    ktvMidiSkinViewBinder2.c.LIZ("midi", str2);
                    if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                        str7 = "0";
                    } else {
                        str7 = ProfileManager.VERSION;
                    }
                    KtvLoggerHelper.LJJJJJL("", "", "midi", str7, str5, 32);
                }
            }
        });
    }
}
