package X;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462870Hyk implements InterfaceC462830Hyg {
    public static final C462870Hyk a = new C462870Hyk();
    public static final Map<WidgetAddAbilityType, AbstractC463020Hyz> b = new LinkedHashMap();
    public static C453060Hiv c;

    @Override // X.InterfaceC462830Hyg
    public final int getPriority() {
        return 1;
    }

    public final synchronized AbstractC463020Hyz LIZ() {
        int iLIZIZ;
        C462910Hyo c462910Hyo = WidgetAddAbilityType.Companion;
        C453060Hiv c453060Hiv = c;
        Intrinsics.checkNotNull(c453060Hiv);
        iLIZIZ = c453060Hiv.LIZIZ();
        c462910Hyo.getClass();
        return LIZIZ(C462910Hyo.LIZ(iLIZIZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091 A[Catch: all -> 0x00ba, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000d, B:6:0x001a, B:8:0x0022, B:10:0x0033, B:12:0x0037, B:22:0x0050, B:28:0x008d, B:31:0x00ac, B:27:0x007e, B:23:0x005c, B:24:0x006c, B:30:0x0091), top: B:39:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized X.AbstractC463020Hyz LIZIZ(com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.Map<com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType, X.0Hyz> r0 = X.C462870Hyk.b     // Catch: java.lang.Throwable -> Lba
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> Lba
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> Lba
            X.0Hyz r0 = (X.AbstractC463020Hyz) r0     // Catch: java.lang.Throwable -> Lba
            if (r0 != 0) goto Lb8
            X.0Hiv r0 = X.C462870Hyk.c     // Catch: java.lang.Throwable -> Lba
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> Lba
            java.util.List r0 = r0.LJI()     // Catch: java.lang.Throwable -> Lba
            java.util.Iterator r5 = r0.iterator()     // Catch: java.lang.Throwable -> Lba
        L1a:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> Lba
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L45
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> Lba
            r0 = r2
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> Lba
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> Lba
            int r0 = r7.getValue()     // Catch: java.lang.Throwable -> Lba
            if (r1 != r0) goto L1a
        L33:
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> Lba
            if (r2 == 0) goto L91
            r2.intValue()     // Catch: java.lang.Throwable -> Lba
            int[] r1 = X.C462920Hyp.LIZ     // Catch: java.lang.Throwable -> Lba
            int r0 = r7.ordinal()     // Catch: java.lang.Throwable -> Lba
            r1 = r1[r0]     // Catch: java.lang.Throwable -> Lba
            if (r1 == r4) goto L7c
            goto L47
        L45:
            r2 = r3
            goto L33
        L47:
            r0 = 2
            if (r1 == r0) goto L6c
            r0 = 3
            if (r1 == r0) goto L5c
            r0 = 4
            if (r1 == r0) goto L7e
            java.lang.String r1 = "WidgetAddServiceImpl"
            java.lang.String r0 = "[getTargetWidgetAddAbility]can't find ability type:"
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r7)     // Catch: java.lang.Throwable -> Lba
            X.C463080Hz5.LJ(r1, r0)     // Catch: java.lang.Throwable -> Lba
            goto L8d
        L5c:
            java.util.Map<com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType, X.0Hyz> r2 = X.C462870Hyk.b     // Catch: java.lang.Throwable -> Lba
            com.bytedance.user.engagement.widget.add.ability.SysDialogAbility r1 = new com.bytedance.user.engagement.widget.add.ability.SysDialogAbility     // Catch: java.lang.Throwable -> Lba
            X.0Hiv r0 = X.C462870Hyk.c     // Catch: java.lang.Throwable -> Lba
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> Lba
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lba
            r2.put(r7, r1)     // Catch: java.lang.Throwable -> Lba
            goto L8d
        L6c:
            java.util.Map<com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType, X.0Hyz> r2 = X.C462870Hyk.b     // Catch: java.lang.Throwable -> Lba
            com.bytedance.user.engagement.widget.add.ability.AppDialogAbility r1 = new com.bytedance.user.engagement.widget.add.ability.AppDialogAbility     // Catch: java.lang.Throwable -> Lba
            X.0Hiv r0 = X.C462870Hyk.c     // Catch: java.lang.Throwable -> Lba
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> Lba
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lba
            r2.put(r7, r1)     // Catch: java.lang.Throwable -> Lba
            goto L8d
        L7c:
            monitor-exit(r6)
            return r3
        L7e:
            java.util.Map<com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType, X.0Hyz> r2 = X.C462870Hyk.b     // Catch: java.lang.Throwable -> Lba
            X.0Hz1 r1 = new X.0Hz1     // Catch: java.lang.Throwable -> Lba
            X.0Hiv r0 = X.C462870Hyk.c     // Catch: java.lang.Throwable -> Lba
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> Lba
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lba
            r2.put(r7, r1)     // Catch: java.lang.Throwable -> Lba
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lba
            if (r0 != 0) goto Lac
        L91:
            java.lang.String r2 = "WidgetAddServiceImpl"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lba
            r1.<init>()     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = "[getTargetWidgetAddAbility]cur device not support "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lba
            r1.append(r7)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = " ability"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lba
            X.C463080Hz5.LJ(r2, r0)     // Catch: java.lang.Throwable -> Lba
        Lac:
            java.util.Map<com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType, X.0Hyz> r0 = X.C462870Hyk.b     // Catch: java.lang.Throwable -> Lba
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> Lba
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> Lba
            X.0Hyz r0 = (X.AbstractC463020Hyz) r0     // Catch: java.lang.Throwable -> Lba
            monitor-exit(r6)
            return r0
        Lb8:
            monitor-exit(r6)
            return r0
        Lba:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C462870Hyk.LIZIZ(com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType):X.0Hyz");
    }

    @Override // X.InterfaceC462830Hyg
    public final void LJI(C446290HVg launchComponent) {
        Intent intent;
        String className;
        Bundle extras;
        int[] intArray;
        Intrinsics.checkNotNullParameter(launchComponent, "launchComponent");
        C463080Hz5.LIZ("WidgetAddServiceImpl", Intrinsics.stringPlus("[onComponentLaunch]launchComponent type is  ", Integer.valueOf(launchComponent.LIZ)));
        if (launchComponent.LIZ == 2 && (intent = launchComponent.LIZIZ) != null) {
            C463080Hz5.LIZ("WidgetAddServiceImpl", Intrinsics.stringPlus("[onComponentLaunch]launchComponent action is  ", intent.getAction()));
            InterfaceC462930Hyq.LIZ.getClass();
            if (ArraysKt___ArraysKt.contains(C462940Hyr.LIZIZ, intent.getAction())) {
                a.getClass();
                ComponentName component = intent.getComponent();
                if (component == null) {
                    className = null;
                } else {
                    className = component.getClassName();
                }
                C463080Hz5.LIZ("WidgetAddServiceImpl", Intrinsics.stringPlus("[onWidgetUpdate]intent:", className));
                Iterator it = ((LinkedHashMap) b).entrySet().iterator();
                while (it.hasNext()) {
                    AbstractC463020Hyz abstractC463020Hyz = (AbstractC463020Hyz) ((Map.Entry) it.next()).getValue();
                    abstractC463020Hyz.getClass();
                    C463080Hz5.LIZ(abstractC463020Hyz.LJI(), Intrinsics.stringPlus("[onWidgetUpdate]:", intent.getComponent()));
                    ComponentName component2 = intent.getComponent();
                    if (component2 != null && (extras = intent.getExtras()) != null && (intArray = extras.getIntArray("appWidgetIds")) != null) {
                        int length = intArray.length;
                        int i = 0;
                        while (i < length) {
                            int i2 = intArray[i];
                            i++;
                            ComponentName componentName = abstractC463020Hyz.f;
                            if (componentName != null && TextUtils.equals(component2.flattenToString(), componentName.flattenToString())) {
                                C462840Hyh.LIZ.LIZIZ(i2, abstractC463020Hyz.c, "auth_pop");
                                WidgetEventServiceImpl.a.LJJII(i2, abstractC463020Hyz.c, "auth_pop", System.currentTimeMillis(), abstractC463020Hyz.LJFF());
                                abstractC463020Hyz.LJIIIZ();
                            }
                        }
                    }
                }
            }
        }
    }
}
