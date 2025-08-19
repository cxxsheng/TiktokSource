package com.bytedance.android.livesdk.announcement.instruction;

import X.C06A6;
import X.C1460690o0O;
import X.C15FL;
import X.C1621630sBy;
import X.C21244817yF;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.announcement.instruction.ImageDescView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.live.model.AnnouncementInstructionImage;
import com.bytedance.android.livesdk.live.model.AnnouncementInstructionInfo;
import com.bytedance.android.livesdk.live.model.AnnouncementInstructionTitle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnouncementInstructionDialog extends LiveDialogFragment {
    public static final C15FL Companion = new C15FL();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy themeInfo$delegate;
    public boolean whiteTheme;

    @JvmStatic
    public static final void open(Context context, boolean z) {
        Companion.getClass();
        C15FL.LIZ(context, z);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final C21244817yF getThemeInfo() {
        return (C21244817yF) this.themeInfo$delegate.getValue();
    }

    public AnnouncementInstructionDialog() {
        setNoTitleAndCancelOutside(true);
        this.themeInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 53));
    }

    private final List<AnnouncementInstructionInfo> getDefaultConfig() {
        ArrayList arrayList = new ArrayList();
        AnnouncementInstructionTitle announcementInstructionTitle = new AnnouncementInstructionTitle("在以下位置展示公告内容");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new AnnouncementInstructionImage("个人页直播动态：", "http://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/announcement_instruction_dynamic_new.png", 343, 252));
        arrayList2.add(new AnnouncementInstructionImage("直播关播页：", "http://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/anouncement_instruction_live_end_new.png", 343, 225));
        arrayList2.add(new AnnouncementInstructionImage("更多直播，关注主播列表：", "http://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/announcement_instruction_feed.png", 343, 155));
        arrayList.add(new AnnouncementInstructionInfo(announcementInstructionTitle, arrayList2));
        AnnouncementInstructionTitle announcementInstructionTitle2 = new AnnouncementInstructionTitle("在以下位置单独展示预告时间");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new AnnouncementInstructionImage("直播间介绍：", "http://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/announcement_instruction_message.png", 343, 163));
        arrayList3.add(new AnnouncementInstructionImage("直播间贴纸：", "http://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/announcement_instrucetion_live_room.png", 343, 103));
        if (C1460690o0O.LIZ.getValue().booleanValue()) {
            arrayList3.add(new AnnouncementInstructionImage("直播间推送：", "http://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/announcement_instruction_highlight_new.png", 343, 103));
        } else if (C06A6.LIZ.getValue().booleanValue()) {
            arrayList3.add(new AnnouncementInstructionImage("直播间推送：", "http://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/announcement_instruction_highlight.png", 343, 103));
        }
        arrayList.add(new AnnouncementInstructionInfo(announcementInstructionTitle2, arrayList3));
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
        setShouldUseNewPanel(true);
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, (int) (C1621630sBy.LJIL() * 0.73f));
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getContext() != null) {
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.qc1);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
            List<AnnouncementInstructionInfo> defaultConfig = (List) new SSettingKey<List<? extends AnnouncementInstructionInfo>>() { // from class: X.0B0A
                {
                    CollectionsKt__CollectionsKt.emptyList();
                    CollectionsKt__CollectionsKt.emptyList();
                }
            }.getValue();
            if (defaultConfig.isEmpty()) {
                defaultConfig = getDefaultConfig();
            }
            final ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(defaultConfig);
            for (AnnouncementInstructionInfo announcementInstructionInfo : defaultConfig) {
                arrayList.add(announcementInstructionInfo.getHeader());
                arrayList.addAll(announcementInstructionInfo.getList());
            }
            RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.qc1);
            final Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            final boolean z = this.whiteTheme;
            recyclerView2.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(context2, arrayList, z) { // from class: X.17yG
                public final Context a;
                public final List<Object> b;
                public final boolean c;
                public final int d;
                public final int e;
                public final int f;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemViewType(int i) {
                    Object obj = this.b.get(i);
                    if (obj instanceof AnnouncementInstructionTitle) {
                        return this.d;
                    }
                    if (obj instanceof AnnouncementInstructionImage) {
                        return this.e;
                    }
                    return this.f;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup view2, int i) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (i == this.d) {
                        final AppCompatTextView appCompatTextView = new AppCompatTextView(this.a, this.c) { // from class: X.040P
                            @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.instruction.TitleView", "com_bytedance_android_livesdk_announcement_instruction_TitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(ctx);
                                Intrinsics.checkNotNullParameter(ctx, "ctx");
                                setPadding(C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(14.0f), C1621630sBy.LIZJ(16.0f), 0);
                                setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
                                setTextSize(1, 15.0f);
                                if (z) {
                                    setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ebd));
                                } else {
                                    setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061eb1));
                                }
                            }
                        };
                        return new RecyclerView.ViewHolder(appCompatTextView) { // from class: X.17yH
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(appCompatTextView);
                                Intrinsics.checkNotNullParameter(appCompatTextView, "view");
                            }
                        };
                    }
                    if (i == this.e) {
                        final ImageDescView imageDescView = new ImageDescView(this.a, this.c);
                        return new RecyclerView.ViewHolder(imageDescView) { // from class: X.17yH
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(imageDescView);
                                Intrinsics.checkNotNullParameter(imageDescView, "view");
                            }
                        };
                    }
                    final View view3 = new View(this.a);
                    return new RecyclerView.ViewHolder(view3) { // from class: X.17yH
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(view3);
                            Intrinsics.checkNotNullParameter(view3, "view");
                        }
                    };
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "holder"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        android.view.View r6 = r8.itemView
                        boolean r0 = r6 instanceof X.C040P
                        if (r0 == 0) goto L30
                        java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.instruction.TitleView"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
                        android.widget.TextView r6 = (android.widget.TextView) r6
                        java.util.List<java.lang.Object> r0 = r7.b
                        java.lang.Object r1 = r0.get(r9)
                        boolean r0 = r1 instanceof com.bytedance.android.livesdk.live.model.AnnouncementInstructionTitle
                        if (r0 == 0) goto L2d
                        com.bytedance.android.livesdk.live.model.AnnouncementInstructionTitle r1 = (com.bytedance.android.livesdk.live.model.AnnouncementInstructionTitle) r1
                        if (r1 == 0) goto L2d
                        r6.getClass()
                        java.lang.String r0 = r1.getContent()
                        if (r0 == 0) goto L2d
                    L29:
                        r6.setText(r0)
                    L2c:
                        return
                    L2d:
                        java.lang.String r0 = ""
                        goto L29
                    L30:
                        boolean r0 = r6 instanceof com.bytedance.android.livesdk.announcement.instruction.ImageDescView
                        if (r0 == 0) goto L2c
                        java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.instruction.ImageDescView"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
                        com.bytedance.android.livesdk.announcement.instruction.ImageDescView r6 = (com.bytedance.android.livesdk.announcement.instruction.ImageDescView) r6
                        java.util.List<java.lang.Object> r0 = r7.b
                        java.lang.Object r5 = r0.get(r9)
                        boolean r0 = r5 instanceof com.bytedance.android.livesdk.live.model.AnnouncementInstructionImage
                        if (r0 == 0) goto La3
                        com.bytedance.android.livesdk.live.model.AnnouncementInstructionImage r5 = (com.bytedance.android.livesdk.live.model.AnnouncementInstructionImage) r5
                        if (r5 == 0) goto La3
                        kotlin.Lazy r0 = r6.a
                        java.lang.Object r1 = r0.getValue()
                        android.widget.TextView r1 = (android.widget.TextView) r1
                        java.lang.String r0 = r5.getTitle()
                        r1.setText(r0)
                        int r0 = r5.getWidth()
                        float r1 = (float) r0
                        r0 = 1065353216(0x3f800000, float:1.0)
                        float r1 = r1 * r0
                        int r0 = r5.getHeight()
                        float r0 = (float) r0
                        float r1 = r1 / r0
                        int r4 = r6.c
                        float r0 = (float) r4
                        float r0 = r0 / r1
                        int r3 = (int) r0
                        kotlin.Lazy r0 = r6.b
                        java.lang.Object r2 = r0.getValue()
                        android.view.View r2 = (android.view.View) r2
                        android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
                        r1.<init>(r4, r3)
                        r0 = 1094713344(0x41400000, float:12.0)
                        int r0 = X.C1621630sBy.LIZJ(r0)
                        r1.topMargin = r0
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
                        kotlin.Lazy r0 = r6.b
                        java.lang.Object r3 = r0.getValue()
                        android.widget.ImageView r3 = (android.widget.ImageView) r3
                        com.bytedance.android.live.base.model.ImageModel r2 = new com.bytedance.android.live.base.model.ImageModel
                        java.lang.String r1 = r5.getContent()
                        java.lang.String r0 = r5.getContent()
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        r2.<init>(r1, r0)
                        r0 = 2131107500(0x7f061eac, float:1.782758E38)
                        com.bytedance.android.live.core.utils.ImageUtil.LJ(r3, r2, r0)
                        return
                    La3:
                        r6.getClass()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21244917yG.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
                }

                {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(arrayList, "datas");
                    this.a = context2;
                    this.b = arrayList;
                    this.c = z;
                    this.d = 1;
                    this.e = 2;
                    this.f = 3;
                }
            });
        }
        _$_findCachedViewById(R.id.qcp).setBackground(getThemeInfo().LIZ);
        ((TextView) _$_findCachedViewById(R.id.qdk)).setTextColor(getThemeInfo().LIZIZ);
        _$_findCachedViewById(R.id.qbz).setBackgroundColor(getThemeInfo().LIZJ);
        ((ImageView) _$_findCachedViewById(R.id.qcd)).setImageDrawable(getThemeInfo().LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qcd), new ACListenerS40S0100000_2(this, 529));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3925, viewGroup, false);
    }
}
