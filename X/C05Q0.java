package X;

import X.C0XNL;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.ATListenerS246S0000000_1;
import Y.ATListenerS443S0200000_2;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData;
import com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo;
import com.ss.android.ugc.push.permission_dialog.dynamic.DynamicDialogFragment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.05Q0, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05Q0 {
    /* JADX WARN: Removed duplicated region for block: B:67:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList LIZ(com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData r13) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C05Q0.LIZ(com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData):java.util.ArrayList");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(BasePushDynamicData basePushDynamicData, final View view, final DynamicDialogFragment fragment) {
        ViewOnClickListenerC1229204kh viewOnClickListenerC1229204kh;
        long j;
        String value;
        int iIntValue;
        Integer id = basePushDynamicData.getId();
        if (id != null) {
            view.setId(id.intValue());
            SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicViewFactory$Companion.setBasePushDynamicView()");
        }
        ArrayList<Integer> padding = basePushDynamicData.getPadding();
        if (padding != null) {
            IntRange intRange = new IntRange(0, 3);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(padding, ((IntIterator) it).nextInt());
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                arrayList.add(Integer.valueOf(UnitUtils.dp2px(iIntValue)));
            }
            view.setPadding(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue(), ((Number) arrayList.get(2)).intValue(), ((Number) arrayList.get(3)).intValue());
        }
        ArrayList<PushDynamicActionInfo> actions = basePushDynamicData.getActions();
        if (actions != null) {
            Iterator<PushDynamicActionInfo> it2 = actions.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                PushDynamicActionInfo next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final PushDynamicActionInfo action = next;
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Object tag = view.getTag(R.id.u8u);
                if (tag instanceof ViewOnClickListenerC1229204kh) {
                    viewOnClickListenerC1229204kh = (ViewOnClickListenerC1229204kh) tag;
                } else {
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X.04kh
                        public final List<View.OnClickListener> a = new ArrayList();

                        public final void LIZ(View.OnClickListener listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            ((ArrayList) this.a).add(listener);
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1229204kh.class.getName());
                                LIZIZ(this, view2);
                            }
                        }

                        public static void LIZIZ(ViewOnClickListenerC1229204kh viewOnClickListenerC1229204kh2, View view2) {
                            String simpleName;
                            Iterator it3 = ((ArrayList) viewOnClickListenerC1229204kh2.a).iterator();
                            while (it3.hasNext()) {
                                ((View.OnClickListener) it3.next()).onClick(view2);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1229204kh2.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.dy.MultiClickListener", "com_ss_android_ugc_push_permission_dialog_dynamic_MultiClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                    view.setTag(R.id.u8u, onClickListener);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
                    viewOnClickListenerC1229204kh = onClickListener;
                }
                String name = action.getName();
                if (name != null) {
                    switch (name.hashCode()) {
                        case -1606550618:
                            if (!name.equals("jump_notification_settings")) {
                                break;
                            } else {
                                int i = C916303bK.LIZ;
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS246S0000000_1(0));
                                viewOnClickListenerC1229204kh.LIZ(new View.OnClickListener() { // from class: com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicActionHelper$setAction$1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ViewEventTracker.onViewClick(view2);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view2);
                                        } else {
                                            OperateMonitor.onClick(view2, PushDynamicActionHelper$setAction$1.class.getName());
                                            LIZ(this, view2);
                                        }
                                    }

                                    @DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicActionHelper$setAction$1$1", f = "PushDynamicActionHelper.kt", i = {}, l = {32, MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
                                    /* renamed from: com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicActionHelper$setAction$1$1, reason: invalid class name */
                                    /* loaded from: classes45.dex */
                                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        public final /* synthetic */ BasePermissionDynamicFragment $fragment;
                                        public Object L$0;
                                        public int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public AnonymousClass1(BasePermissionDynamicFragment basePermissionDynamicFragment, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$fragment = basePermissionDynamicFragment;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$fragment, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                                            /*
                                                r6 = this;
                                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                                int r0 = r6.label
                                                r2 = 2
                                                r4 = 0
                                                r1 = 1
                                                if (r0 == 0) goto L57
                                                if (r0 == r1) goto L67
                                                if (r0 != r2) goto L81
                                                java.lang.Object r5 = r6.L$0
                                                java.util.Iterator r5 = (java.util.Iterator) r5
                                                kotlin.ResultKt.throwOnFailure(r7)
                                            L16:
                                                boolean r0 = r5.hasNext()
                                                if (r0 == 0) goto L89
                                                java.lang.Object r4 = r5.next()
                                                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                                                java.lang.Object r0 = r4.getKey()
                                                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                                                int r0 = r0.length()
                                                if (r0 <= 0) goto L16
                                                java.lang.Object r0 = r4.getValue()
                                                java.lang.Number r0 = (java.lang.Number) r0
                                                int r0 = r0.intValue()
                                                if (r0 < 0) goto L16
                                                com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
                                                java.lang.Object r1 = r4.getKey()
                                                java.lang.String r1 = (java.lang.String) r1
                                                java.lang.Object r0 = r4.getValue()
                                                java.lang.Number r0 = (java.lang.Number) r0
                                                int r0 = r0.intValue()
                                                r6.L$0 = r5
                                                r6.label = r2
                                                java.lang.Object r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZIZ(r0, r1, r6)
                                                if (r0 != r3) goto L16
                                                return r3
                                            L57:
                                                kotlin.ResultKt.throwOnFailure(r7)
                                                com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
                                                r6.label = r1
                                                java.lang.String r0 = "receive_push_range"
                                                java.lang.Object r7 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZIZ(r4, r0, r6)
                                                if (r7 != r3) goto L6a
                                                return r3
                                            L67:
                                                kotlin.ResultKt.throwOnFailure(r7)
                                            L6a:
                                                com.ss.android.ugc.aweme.base.api.BaseResponse r7 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r7
                                                if (r7 == 0) goto L89
                                                int r0 = r7.error_code
                                                if (r0 != 0) goto L89
                                                com.ss.android.ugc.push.permission_dialog.dynamic.BasePermissionDynamicFragment r0 = r6.$fragment
                                                java.util.Map r0 = r0.getUpdateSettingsMap()
                                                java.util.Set r0 = r0.entrySet()
                                                java.util.Iterator r5 = r0.iterator()
                                                goto L16
                                            L81:
                                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                                r1.<init>(r0)
                                                throw r1
                                            L89:
                                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                                return r0
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicActionHelper$setAction$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                        }
                                    }

                                    public static void LIZ(PushDynamicActionHelper$setAction$1 pushDynamicActionHelper$setAction$1, View view2) {
                                        fragment.tryOpenNotificationPermission();
                                        String simpleName = null;
                                        if (!fragment.getUpdateSettingsMap().isEmpty()) {
                                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(fragment, null), 3, null);
                                        }
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(pushDynamicActionHelper$setAction$1.toString());
                                                sb.append(',');
                                                if (view2 != null) {
                                                    simpleName = view2.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.dy.PushDynamicActionHelper$setAction$1", "com_ss_android_ugc_push_permission_dialog_dynamic_PushDynamicActionHelper$setAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                                break;
                            }
                        case -1367724422:
                            if (!name.equals("cancel")) {
                                break;
                            } else {
                                viewOnClickListenerC1229204kh.LIZ(new ACListenerS40S0100000_2(fragment, 4474));
                                break;
                            }
                        case -503572486:
                            if (!name.equals("auto_dismiss")) {
                                break;
                            } else {
                                try {
                                    value = action.getValue();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.dy.PushDynamicActionHelper", "setAction", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                if (value != null) {
                                    j = Long.parseLong(value);
                                } else {
                                    j = 5000;
                                }
                                fragment.autoDismiss(j);
                                break;
                            }
                        case -179684605:
                            if (!name.equals("update_content")) {
                                break;
                            } else {
                                viewOnClickListenerC1229204kh.LIZ(new ACListenerS16S0200000_2(action, view, 1213));
                                break;
                            }
                        case 93819220:
                            if (!name.equals("blank")) {
                                break;
                            } else {
                                viewOnClickListenerC1229204kh.LIZ(new View.OnClickListener() { // from class: X.04il
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ViewEventTracker.onViewClick(view2);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view2);
                                        } else {
                                            OperateMonitor.onClick(view2, ViewOnClickListenerC1217204il.class.getName());
                                            LIZ(this, view2);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1217204il viewOnClickListenerC1217204il, View view2) {
                                        String simpleName;
                                        viewOnClickListenerC1217204il.getClass();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1217204il.toString());
                                                sb.append(',');
                                                if (view2 == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view2.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.pus.per3.dy.PushDynamicActionHelper$setAction$9", "com_ss_android_ugc_push_permission_dialog_dynamic_PushDynamicActionHelper$setAction$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                                break;
                            }
                        case 94756344:
                            if (!name.equals("close")) {
                                break;
                            } else {
                                viewOnClickListenerC1229204kh.LIZ(new ACListenerS40S0100000_2(fragment, 4473));
                                break;
                            }
                        case 341631630:
                            if (!name.equals("mob_param")) {
                                break;
                            } else {
                                viewOnClickListenerC1229204kh.LIZ(new ACListenerS16S0200000_2(fragment, action, 1214));
                                break;
                            }
                        case 599561924:
                            if (!name.equals("update_single_settings")) {
                                break;
                            } else {
                                viewOnClickListenerC1229204kh.LIZ(new View.OnClickListener() { // from class: com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicActionHelper$setAction$3
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ViewEventTracker.onViewClick(view2);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view2);
                                        } else {
                                            OperateMonitor.onClick(view2, PushDynamicActionHelper$setAction$3.class.getName());
                                            LIZ(this, view2);
                                        }
                                    }

                                    @DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicActionHelper$setAction$3$1", f = "PushDynamicActionHelper.kt", i = {}, l = {66, 69}, m = "invokeSuspend", n = {}, s = {})
                                    /* renamed from: com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicActionHelper$setAction$3$1, reason: invalid class name */
                                    /* loaded from: classes45.dex */
                                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        public final /* synthetic */ PushDynamicActionInfo $action;
                                        public Object L$0;
                                        public Object L$1;
                                        public int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public AnonymousClass1(PushDynamicActionInfo pushDynamicActionInfo, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$action = pushDynamicActionInfo;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$action, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.NumberFormatException {
                                            /*
                                                r13 = this;
                                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                                int r0 = r13.label
                                                r6 = 2
                                                r2 = 1
                                                if (r0 == 0) goto L20
                                                if (r0 == r2) goto L14
                                                if (r0 != r6) goto L97
                                                kotlin.ResultKt.throwOnFailure(r14)
                                            L11:
                                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                                return r0
                                            L14:
                                                java.lang.Object r5 = r13.L$1
                                                java.util.Iterator r5 = (java.util.Iterator) r5
                                                java.lang.Object r4 = r13.L$0
                                                com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo r4 = (com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo) r4
                                                kotlin.ResultKt.throwOnFailure(r14)
                                                goto L50
                                            L20:
                                                kotlin.ResultKt.throwOnFailure(r14)
                                                com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo r0 = r13.$action
                                                java.lang.String r7 = r0.getKey()
                                                java.lang.String r5 = ""
                                                if (r7 != 0) goto L2e
                                                r7 = r5
                                            L2e:
                                                boolean r0 = android.text.TextUtils.isEmpty(r7)
                                                if (r0 != 0) goto L11
                                                java.lang.String r4 = ","
                                                r3 = 0
                                                r0 = 0
                                                boolean r0 = kotlin.text.StringsKt.contains$default(r7, r4, r3, r6, r0)
                                                if (r0 == 0) goto L77
                                                java.lang.String[] r8 = new java.lang.String[]{r4}
                                                r9 = 0
                                                r11 = 6
                                                r12 = 0
                                                r10 = r9
                                                java.util.List r0 = kotlin.text.StringsKt.split$default(r7, r8, r9, r10, r11, r12)
                                                com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo r4 = r13.$action
                                                java.util.Iterator r5 = r0.iterator()
                                            L50:
                                                boolean r0 = r5.hasNext()
                                                if (r0 == 0) goto L11
                                                java.lang.Object r3 = r5.next()
                                                java.lang.String r3 = (java.lang.String) r3
                                                com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
                                                java.lang.String r0 = r4.getValue()
                                                if (r0 == 0) goto L75
                                                int r0 = java.lang.Integer.parseInt(r0)
                                            L68:
                                                r13.L$0 = r4
                                                r13.L$1 = r5
                                                r13.label = r2
                                                java.lang.Object r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZIZ(r0, r3, r13)
                                                if (r0 != r1) goto L50
                                                return r1
                                            L75:
                                                r0 = 1
                                                goto L68
                                            L77:
                                                com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
                                                com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo r0 = r13.$action
                                                java.lang.String r0 = r0.getKey()
                                                if (r0 == 0) goto L82
                                                r5 = r0
                                            L82:
                                                com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo r0 = r13.$action
                                                java.lang.String r0 = r0.getValue()
                                                if (r0 == 0) goto L8e
                                                int r2 = java.lang.Integer.parseInt(r0)
                                            L8e:
                                                r13.label = r6
                                                java.lang.Object r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZIZ(r2, r5, r13)
                                                if (r0 != r1) goto L11
                                                return r1
                                            L97:
                                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                                r1.<init>(r0)
                                                throw r1
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicActionHelper$setAction$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                        }
                                    }

                                    public static void LIZ(PushDynamicActionHelper$setAction$3 pushDynamicActionHelper$setAction$3, View view2) {
                                        pushDynamicActionHelper$setAction$3.getClass();
                                        String simpleName = null;
                                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(action, null), 3, null);
                                        DuxToast.showText(view.getContext(), R.string.__res_0x7f117269);
                                        fragment.reportPositiveBtnClick();
                                        fragment.dismissAllowingStateLoss();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(pushDynamicActionHelper$setAction$3.toString());
                                                sb.append(',');
                                                if (view2 != null) {
                                                    simpleName = view2.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.pus.per3.dy.PushDynamicActionHelper$setAction$3", "com_ss_android_ugc_push_permission_dialog_dynamic_PushDynamicActionHelper$setAction$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                                break;
                            }
                        case 726697689:
                            if (!name.equals("update_settings")) {
                                break;
                            } else {
                                viewOnClickListenerC1229204kh.LIZ(new ACListenerS4S0300000_2(fragment, action, view, 169));
                                break;
                            }
                        case 1202070632:
                            if (!name.equals("penetrate")) {
                                break;
                            } else {
                                fragment.setPopViewNotice(true);
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS443S0200000_2(fragment, action, 4));
                                break;
                            }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, viewOnClickListenerC1229204kh);
            }
        }
    }
}
