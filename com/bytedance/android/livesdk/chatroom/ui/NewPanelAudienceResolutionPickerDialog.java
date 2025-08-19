package com.bytedance.android.livesdk.chatroom.ui;

import X.C06SV;
import X.C0XNL;
import X.C1950007df;
import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionItemInfo;
import com.bytedance.android.livesdk.chatroom.ui.NewPanelAudienceResolutionPickerDialog;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes34.dex */
public final class NewPanelAudienceResolutionPickerDialog extends CommonStandardBottomDialog {
    public final List<AudienceResolutionItemInfo> dataList;
    public final Function1<String, Unit> selectedCallback;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3931;
    }

    public final List<AudienceResolutionItemInfo> getDataList() {
        return this.dataList;
    }

    public final Function1<String, Unit> getSelectedCallback() {
        return this.selectedCallback;
    }

    private final RecyclerView.Adapter<C1950007df> createAdapter() {
        return new RecyclerView.Adapter<C1950007df>() { // from class: X.07de
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.getDataList().size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C1950007df(new NewPanelAudienceResolutionPickerDialog.ResolutionItemView(context, new ALambdaS887S0100000_3(this.a, 456)));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C1950007df holder = (C1950007df) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                AudienceResolutionItemInfo audienceResolutionItemInfo = this.a.getDataList().get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(audienceResolutionItemInfo, "audienceResolutionItemInfo");
                NewPanelAudienceResolutionPickerDialog.ResolutionItemView resolutionItemView = holder.a;
                resolutionItemView.getClass();
                resolutionItemView.LIZ().setText(audienceResolutionItemInfo.LIZ);
                resolutionItemView.setBackground(new ColorDrawable(0));
                String str = audienceResolutionItemInfo.LIZLLL;
                int iHashCode = str.hashCode();
                if (iHashCode != -1577166796) {
                    if (iHashCode != 1191572123) {
                        if (iHashCode == 1671308008 && str.equals("disable")) {
                            resolutionItemView.LIZ().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                            resolutionItemView.LIZ().setAlpha(0.5f);
                        }
                    } else if (str.equals("selected")) {
                        resolutionItemView.LIZ().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
                        resolutionItemView.setBackground(resolutionItemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f0864d6));
                    }
                } else if (str.equals("unselected")) {
                    resolutionItemView.LIZ().setTextColor(-1);
                    resolutionItemView.LIZ().setAlpha(0.9f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(resolutionItemView, new ACListenerS17S0200000_3(audienceResolutionItemInfo, resolutionItemView, 29));
            }
        };
    }

    /* loaded from: classes12.dex */
    public static final class ResolutionItemView extends FrameLayout {
        public final Function1<String, Unit> a;
        public final Lazy b;

        public final TextView LIZ() {
            return (TextView) this.b.getValue();
        }

        @Override // android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, this);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.NewPanelAudienceResolutionPickerDialog$ResolutionItemView", "com_bytedance_android_livesdk_chatroom_ui_NewPanelAudienceResolutionPickerDialog$ResolutionItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ResolutionItemView(Context context, Function1<? super String, Unit> selectedCallback) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(selectedCallback, "selectedCallback");
            this.a = selectedCallback;
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 17));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, (int) C06SV.LIZ(context, 32.0f));
            marginLayoutParams.bottomMargin = (int) C06SV.LIZ(context, 15.0f);
            marginLayoutParams.leftMargin = (int) C06SV.LIZ(context, 4.0f);
            marginLayoutParams.rightMargin = (int) C06SV.LIZ(context, 4.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            addView(LIZ());
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.NewPanelAudienceResolutionPickerDialog$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends Lambda implements Function1<String, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((RecyclerView) findViewById(R.id.qb4)).setLayoutManager(new GridLayoutManager(getContext(), 3, 1, false));
        ((RecyclerView) findViewById(R.id.qb4)).setAdapter(createAdapter());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NewPanelAudienceResolutionPickerDialog(Context context, List<AudienceResolutionItemInfo> dataList, Function1<? super String, Unit> selectedCallback) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(selectedCallback, "selectedCallback");
        this.dataList = dataList;
        this.selectedCallback = selectedCallback;
    }
}
