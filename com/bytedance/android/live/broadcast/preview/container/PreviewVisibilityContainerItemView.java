package com.bytedance.android.live.broadcast.preview.container;

import X.C05B5;
import X.C05B6;
import X.C0XNL;
import X.C1388505Ou;
import X.C1621630sBy;
import X.C635680Opn;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.LiveGroupData;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerItemView;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class PreviewVisibilityContainerItemView extends ConstraintLayout {
    public Map<Integer, View> a;
    public Function1<? super Integer, Unit> b;
    public int c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;

    public final boolean getEnable() {
        return this.g;
    }

    public final String getItemTitle() {
        return this.d;
    }

    public final Function1<Integer, Unit> getOnEditIconClickListener() {
        return this.b;
    }

    public final String getPeopleCount() {
        return this.e;
    }

    public final int getStartLiveVisibility() {
        return this.c;
    }

    public final void setOnEditIconClickListener(Function1<? super Integer, Unit> function1) {
        this.b = function1;
    }

    public final void setStartLiveVisibility(int i) {
        this.c = i;
    }

    public final void setVisibilitySelected(boolean z) {
        this.f = z;
    }

    public final void setItemTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void setPeopleCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.g) {
            return super.dispatchTouchEvent(ev);
        }
        return false;
    }

    public final void setEnable(boolean z) {
        float f;
        this.g = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        setAlpha(f);
    }

    private final void setNextVisibleOrGone(boolean z) {
        int i;
        ImageView imageView = (ImageView) D1(R.id._4vc_res_0x7f0ac807);
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    private final void setSubTitleOrGone(String str) {
        TextView textView = (TextView) D1(R.id._4vd_res_0x7f0ac808);
        if (textView != null) {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(str);
            }
        }
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.con.PreviewVisibilityContainerItemView", "com_bytedance_android_live_broadcast_preview_container_PreviewVisibilityContainerItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSelect(boolean r8) {
        /*
            r7 = this;
            r7.f = r8
            r2 = 2131412996(0x7f0ac804, float:1.84472E38)
            r3 = 0
            r5 = 2131412999(0x7f0ac807, float:1.8447206E38)
            r6 = 1
            r4 = 2131413001(0x7f0ac809, float:1.844721E38)
            if (r8 == 0) goto L65
            r7.setNextVisibleOrGone(r6)
            android.view.View r1 = r7.D1(r5)
            if (r1 == 0) goto L22
            r0 = 2131259469(0x7f08704d, float:1.813581E38)
            android.graphics.drawable.Drawable r0 = X.C1621630sBy.LJIIJJI(r0)
            r1.setBackground(r0)
        L22:
            int r1 = r7.c
            r0 = 3
            if (r1 == r0) goto L39
            r0 = 4
            if (r1 == r0) goto L39
            r0 = 11
            if (r1 == r0) goto L39
            r0 = 12
            if (r1 == r0) goto L39
            r0 = 13
            if (r1 == r0) goto L39
            r0 = 7
            if (r1 != r0) goto L64
        L39:
            android.view.View r4 = r7.D1(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L5b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.d
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = r7.e
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.setText(r0)
        L5b:
            android.view.View r0 = r7.D1(r2)
            if (r0 == 0) goto L64
            r0.setVisibility(r3)
        L64:
            return
        L65:
            android.view.View r1 = r7.D1(r4)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L72
            java.lang.String r0 = r7.d
            r1.setText(r0)
        L72:
            int r1 = r7.c
            if (r1 == 0) goto Lb2
            if (r1 == r6) goto Lb2
            r0 = 2
            if (r1 == r0) goto Lb2
            r0 = 5
            if (r1 == r0) goto L9d
            r0 = 6
            if (r1 == r0) goto Lb2
        L81:
            android.view.View r1 = r7.D1(r5)
            if (r1 == 0) goto L91
            r0 = 2131259468(0x7f08704c, float:1.8135809E38)
            android.graphics.drawable.Drawable r0 = X.C1621630sBy.LJIIJJI(r0)
            r1.setBackground(r0)
        L91:
            android.view.View r1 = r7.D1(r2)
            if (r1 == 0) goto L64
            r0 = 8
            r1.setVisibility(r0)
            return
        L9d:
            X.05Ou r0 = X.C1388505Ou.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            r7.setNextVisibleOrGone(r0)
            goto L81
        Lb2:
            r7.setNextVisibleOrGone(r3)
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerItemView.setSelect(boolean):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewVisibilityContainerItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewVisibilityContainerItemView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = -1;
        this.d = "";
        this.e = "";
        this.g = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3ead, this, true);
        View viewD1 = D1(R.id._4u__res_0x7f0ac804);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, new ACListenerS40S0100000_2(this, 234));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E1(int r10, int r11, int r12) {
        /*
            r9 = this;
            r9.c = r10
            r3 = 0
            java.lang.String r4 = "getString(...)"
            r8 = 2131258533(0x7f086ca5, float:1.8133912E38)
            java.lang.String r2 = ""
            if (r10 == 0) goto L9a
            r7 = 1
            if (r10 == r7) goto L8c
            r0 = 6
            if (r10 == r0) goto L65
            r6 = 2131864495(0x7f11abaf, float:1.936295E38)
            r1 = 12
            if (r10 == r1) goto L44
            r1 = 13
            if (r10 == r1) goto La8
            r0 = r2
        L1e:
            r1 = 2131412997(0x7f0ac805, float:1.8447202E38)
            android.view.View r3 = r9.D1(r1)
            if (r3 == 0) goto L2e
            android.graphics.drawable.Drawable r1 = X.C1621630sBy.LJIIJJI(r8)
            r3.setBackground(r1)
        L2e:
            r9.d = r2
            r1 = 2131413001(0x7f0ac809, float:1.844721E38)
            android.view.View r2 = r9.D1(r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L40
            java.lang.String r1 = r9.d
            r2.setText(r1)
        L40:
            r9.setSubTitleOrGone(r0)
            return
        L44:
            r0 = 2131864473(0x7f11ab99, float:1.9362905E38)
            java.lang.String r5 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            if (r11 != r1) goto L61
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r0 = java.lang.String.valueOf(r12)
            r1[r3] = r0
            java.lang.String r0 = X.C1621630sBy.LJJIIJ(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r9.e = r0
        L61:
            r8 = 2131258528(0x7f086ca0, float:1.8133902E38)
            goto Lc8
        L65:
            r0 = 2131864477(0x7f11ab9d, float:1.9362913E38)
            java.lang.String r2 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            boolean r0 = r9.g
            if (r0 == 0) goto L84
            r0 = 2131864476(0x7f11ab9c, float:1.936291E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
        L7a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r9.setNextVisibleOrGone(r3)
            r8 = 2131258532(0x7f086ca4, float:1.813391E38)
            goto L1e
        L84:
            r0 = 2131864475(0x7f11ab9b, float:1.9362909E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            goto L7a
        L8c:
            r0 = 2131864474(0x7f11ab9a, float:1.9362907E38)
            java.lang.String r5 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            r9.setNextVisibleOrGone(r3)
            goto Lc8
        L9a:
            r0 = 2131864479(0x7f11ab9f, float:1.9362917E38)
            java.lang.String r5 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            r9.setNextVisibleOrGone(r3)
            goto Lc8
        La8:
            r0 = 2131864472(0x7f11ab98, float:1.9362903E38)
            java.lang.String r5 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            if (r11 != r1) goto Lc5
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r0 = java.lang.String.valueOf(r12)
            r1[r3] = r0
            java.lang.String r0 = X.C1621630sBy.LJJIIJ(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r9.e = r0
        Lc5:
            r8 = 2131258529(0x7f086ca1, float:1.8133904E38)
        Lc8:
            r0 = r2
            r2 = r5
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerItemView.E1(int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v71, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v84, types: [T, java.lang.Object, java.lang.String] */
    public final void H1(int i, StartLiveVisibilityContext startLiveVisibilityContext, boolean z, int i2, boolean z2, boolean z3) {
        String str;
        InterfaceC1162704Zy<List<LiveGroupData>> interfaceC1162704ZyQl1;
        List<LiveGroupData> value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtSl1;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtUl1;
        int iIntValue2;
        int i3;
        String strLIZLLL;
        T t2;
        String strLJJIII;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtWl1;
        String strLJJIIJ;
        this.c = i;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = "";
        objectRef.element = "";
        int i4 = R.drawable.__res_0x7f086ca5;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 7) {
                                    if (i != 11) {
                                        str = str2;
                                        if (i == 999) {
                                            Intrinsics.checkNotNullExpressionValue(C1621630sBy.LJJIII(R.string.__res_0x7f11ab7b), "getString(...)");
                                            ?? LJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ab7a);
                                            Intrinsics.checkNotNullExpressionValue(LJJIII, "getString(...)");
                                            objectRef.element = LJJIII;
                                            String strRelease = str2;
                                            if (startLiveVisibilityContext != null) {
                                                InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveVisibilityContext.z.LIZ(startLiveVisibilityContext, StartLiveVisibilityContext.T[17]);
                                                String strRelease2 = str2;
                                                if (interfaceC1162304Zu != null) {
                                                    String str3 = (String) interfaceC1162304Zu.getValue();
                                                    strRelease2 = str2;
                                                    if (str3 != null) {
                                                        strRelease2 = str2;
                                                        if (str3.length() > 0) {
                                                            StringBuilder sb = StringBuilderCache.get();
                                                            sb.append("");
                                                            sb.append((char) 65306);
                                                            sb.append(str3);
                                                            strRelease2 = StringBuilderCache.release(sb);
                                                        }
                                                    }
                                                }
                                                InterfaceC1162304Zu interfaceC1162304Zu2 = (InterfaceC1162304Zu) startLiveVisibilityContext.A.LIZ(startLiveVisibilityContext, StartLiveVisibilityContext.T[18]);
                                                strRelease = strRelease2;
                                                if (interfaceC1162304Zu2 != null) {
                                                    String str4 = (String) interfaceC1162304Zu2.getValue();
                                                    strRelease = strRelease2;
                                                    if (str4 != null) {
                                                        strRelease = strRelease2;
                                                        if (str4.length() > 0) {
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append(strRelease2);
                                                            sb2.append((char) 183);
                                                            sb2.append(str4);
                                                            strRelease = StringBuilderCache.release(sb2);
                                                        }
                                                    }
                                                }
                                            }
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11ab7b));
                                            sb3.append(strRelease);
                                            String strRelease3 = StringBuilderCache.release(sb3);
                                            i4 = R.drawable.__res_0x7f086c9e;
                                            str = strRelease3;
                                        }
                                    } else {
                                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11abbd);
                                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                                        ?? LJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11abbb);
                                        Intrinsics.checkNotNullExpressionValue(LJJIII2, "getString(...)");
                                        objectRef.element = LJJIII2;
                                        if (startLiveVisibilityContext != null && (interfaceC1162204ZtWl1 = startLiveVisibilityContext.wl1()) != null) {
                                            int iIntValue3 = interfaceC1162204ZtWl1.getValue().intValue();
                                            if (iIntValue3 > 0) {
                                                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11abaf, String.valueOf(iIntValue3 + 1));
                                                Intrinsics.checkNotNull(strLJJIIJ);
                                            } else {
                                                strLJJIIJ = "· 仅自己可见";
                                            }
                                            this.e = strLJJIIJ;
                                        }
                                        i4 = R.drawable.__res_0x7f086ca6;
                                        str = strLJJIII2;
                                    }
                                } else {
                                    if (z) {
                                        strLIZLLL = C05B6.LIZ.getValue().LIZJ();
                                        if (i2 != 0 && i2 != 1) {
                                            if (i2 != 6) {
                                                if (i2 != 12) {
                                                    t2 = str2;
                                                    if (i2 == 13) {
                                                        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11aba0);
                                                        Intrinsics.checkNotNull(strLJJIII3);
                                                        t2 = strLJJIII3;
                                                    }
                                                } else {
                                                    String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11aba1);
                                                    Intrinsics.checkNotNull(strLJJIII4);
                                                    t2 = strLJJIII4;
                                                }
                                            } else {
                                                String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11aba3);
                                                Intrinsics.checkNotNull(strLJJIII5);
                                                t2 = strLJJIII5;
                                            }
                                        } else {
                                            if (z2) {
                                                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aba2);
                                            } else {
                                                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aba4);
                                            }
                                            Intrinsics.checkNotNull(strLJJIII);
                                            t2 = strLJJIII;
                                        }
                                    } else {
                                        strLIZLLL = C05B6.LIZ.getValue().LIZLLL();
                                        String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11aba5);
                                        Intrinsics.checkNotNull(strLJJIII6);
                                        t2 = strLJJIII6;
                                    }
                                    objectRef.element = t2;
                                    i4 = R.drawable.__res_0x7f086ca3;
                                    str = strLIZLLL;
                                }
                            } else {
                                String strLJJIII7 = C1621630sBy.LJJIII(R.string.__res_0x7f11abc1);
                                Intrinsics.checkNotNullExpressionValue(strLJJIII7, "getString(...)");
                                C1388505Ou c1388505Ou = C1388505Ou.LIZ;
                                if (c1388505Ou.getValue().booleanValue()) {
                                    if (z3) {
                                        i3 = R.string.__res_0x7f11b05c;
                                    } else {
                                        i3 = R.string.__res_0x7f11b05b;
                                    }
                                } else if (C05B5.LIZ.getValue().booleanValue()) {
                                    i3 = R.string.__res_0x7f11b04a;
                                } else {
                                    i3 = R.string.__res_0x7f11b04e;
                                }
                                ?? LJJIII3 = C1621630sBy.LJJIII(i3);
                                Intrinsics.checkNotNullExpressionValue(LJJIII3, "getString(...)");
                                objectRef.element = LJJIII3;
                                Boolean value2 = c1388505Ou.getValue();
                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                setNextVisibleOrGone(value2.booleanValue());
                                i4 = R.drawable.__res_0x7f086ca7;
                                str = strLJJIII7;
                            }
                        } else {
                            String strLJJIII8 = C1621630sBy.LJJIII(R.string.__res_0x7f11abb4);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII8, "getString(...)");
                            if (startLiveVisibilityContext != null && (interfaceC1162204ZtUl1 = startLiveVisibilityContext.ul1()) != null && (iIntValue2 = interfaceC1162204ZtUl1.getValue().intValue()) > 0) {
                                String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11abaf, String.valueOf(iIntValue2));
                                Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
                                this.e = strLJJIIJ2;
                            }
                            i4 = R.drawable.__res_0x7f086ca1;
                            str = strLJJIII8;
                        }
                    } else {
                        String strLJJIII9 = C1621630sBy.LJJIII(R.string.__res_0x7f11abb1);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII9, "getString(...)");
                        if (startLiveVisibilityContext != null && (interfaceC1162204ZtSl1 = startLiveVisibilityContext.sl1()) != null && (iIntValue = interfaceC1162204ZtSl1.getValue().intValue()) > 0) {
                            String strLJJIIJ3 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11abaf, String.valueOf(iIntValue));
                            Intrinsics.checkNotNullExpressionValue(strLJJIIJ3, "getString(...)");
                            this.e = strLJJIIJ3;
                        }
                        if (C635680Opn.LIZ().booleanValue() && startLiveVisibilityContext != null && (interfaceC1162704ZyQl1 = startLiveVisibilityContext.ql1()) != null && (value = interfaceC1162704ZyQl1.getValue()) != null && value.size() > 0) {
                            String strLJJIIJ4 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11abae, String.valueOf(value.size()));
                            Intrinsics.checkNotNullExpressionValue(strLJJIIJ4, "getString(...)");
                            this.e = strLJJIIJ4;
                        }
                        i4 = R.drawable.__res_0x7f086ca0;
                        str = strLJJIII9;
                    }
                } else {
                    String strLJJIII10 = C1621630sBy.LJJIII(R.string.__res_0x7f11ab8f);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII10, "getString(...)");
                    setNextVisibleOrGone(false);
                    i4 = R.drawable.__res_0x7f086ca2;
                    str = strLJJIII10;
                }
            } else {
                String strLJJIII11 = C1621630sBy.LJJIII(R.string.__res_0x7f11abac);
                Intrinsics.checkNotNullExpressionValue(strLJJIII11, "getString(...)");
                setNextVisibleOrGone(false);
                str = strLJJIII11;
            }
        } else {
            String strLJJIII12 = C1621630sBy.LJJIII(R.string.__res_0x7f11aba9);
            Intrinsics.checkNotNullExpressionValue(strLJJIII12, "getString(...)");
            setNextVisibleOrGone(false);
            str = strLJJIII12;
        }
        View viewD1 = D1(R.id._4va_res_0x7f0ac805);
        if (viewD1 != null) {
            viewD1.setBackground(C1621630sBy.LJIIJJI(i4));
        }
        this.d = str;
        TextView textView = (TextView) D1(R.id._4ve_res_0x7f0ac809);
        if (textView != null) {
            textView.setText(this.d);
        }
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.05Ot
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String str5;
                CharSequence text;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                PreviewVisibilityContainerItemView previewVisibilityContainerItemView = this.a;
                if (previewVisibilityContainerItemView.f) {
                    str5 = "已选中";
                } else {
                    str5 = "";
                }
                TextView textView2 = (TextView) previewVisibilityContainerItemView.D1(R.id._4ve_res_0x7f0ac809);
                if (textView2 != null) {
                    text = textView2.getText();
                } else {
                    text = null;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str5);
                sb4.append(' ');
                sb4.append((Object) text);
                sb4.append(' ');
                sb4.append(objectRef.element);
                info.setContentDescription(StringBuilderCache.release(sb4));
            }
        });
        setSubTitleOrGone((String) objectRef.element);
    }
}
