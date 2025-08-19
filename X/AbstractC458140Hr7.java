package X;

import Y.AComparatorS64S0000000_10;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageParser;
import android.content.pm.ResolveInfo;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0Hr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC458140Hr7 extends AbstractC458180HrB {
    public static final AComparatorS64S0000000_10 LJIIJ = new AComparatorS64S0000000_10(25);
    public final HashMap<ComponentName, CP> LJII = new HashMap<>();
    public final HashMap<ComponentName, CP> LJIIIIZZ = new HashMap<>();
    public int LJIIIZ;

    /* JADX WARN: Incorrect types in method signature: (Landroid/content/pm/ResolveInfo;TII;)Landroid/content/pm/ComponentInfo; */
    public abstract ComponentInfo LJIIJ(ResolveInfo resolveInfo, PackageParser.IntentInfo intentInfo);

    /* JADX WARN: Incorrect return type in method signature: (I)[TII; */
    public abstract PackageParser.IntentInfo[] LJIILIIL(int i);

    /* JADX WARN: Incorrect types in method signature: (TCP;)Landroid/content/ComponentName; */
    public abstract ComponentName LJIILJJIL(PackageParser.Component component);

    /* JADX WARN: Incorrect return type in method signature: (Landroid/content/ComponentName;)TCP; */
    public final PackageParser.Component LJIIJJI(ComponentName componentName) {
        return (PackageParser.Component) this.LJII.get(componentName);
    }

    /* JADX WARN: Incorrect return type in method signature: (Landroid/content/ComponentName;)TCP; */
    public final PackageParser.Component LJIIL(ComponentName componentName) {
        return (PackageParser.Component) this.LJIIIIZZ.get(componentName);
    }

    /* JADX WARN: Incorrect types in method signature: (TCP;)V */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(android.content.pm.PackageParser.Component r12) {
        /*
            r11 = this;
            android.content.ComponentName r3 = r11.LJIILJJIL(r12)
            java.util.HashMap<android.content.ComponentName, CP> r0 = r11.LJII
            r0.remove(r3)
            X.0Hqu r1 = X.C458010Hqu.LIZIZ()
            android.content.pm.PackageParser$Package r0 = r12.owner
            java.lang.String r0 = r0.packageName
            boolean r0 = r1.LJFF(r0)
            if (r0 == 0) goto L2b
            android.content.ComponentName r2 = new android.content.ComponentName
            android.content.Context r0 = com.bytedance.mira.Mira.LIZ
            java.lang.String r1 = r0.getPackageName()
            java.lang.String r0 = r3.getClassName()
            r2.<init>(r1, r0)
            java.util.HashMap<android.content.ComponentName, CP> r0 = r11.LJIIIIZZ
            r0.remove(r2)
        L2b:
            java.util.ArrayList r0 = r12.intents
            if (r0 == 0) goto Lb7
            java.util.ArrayList r0 = r12.intents
            int r6 = r0.size()
            r5 = 0
            r4 = 0
        L37:
            if (r4 >= r6) goto Lb7
            java.util.ArrayList r0 = r12.intents
            java.lang.Object r3 = r0.get(r4)
            android.content.IntentFilter r3 = (android.content.IntentFilter) r3
            java.util.Iterator r1 = r3.schemesIterator()
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LIZIZ
            int r10 = r11.LJIIIIZZ(r3, r1, r0)
            java.util.Iterator r9 = r3.typesIterator()
            r8 = 0
            if (r9 != 0) goto L73
        L52:
            if (r10 != 0) goto L67
            if (r8 != 0) goto L69
            java.util.Iterator r1 = r3.actionsIterator()
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LJFF
            r11.LJIIIIZZ(r3, r1, r0)
        L5f:
            java.util.HashSet<F extends android.content.IntentFilter> r0 = r11.LIZ
            r0.remove(r3)
            int r4 = r4 + 1
            goto L37
        L67:
            if (r8 == 0) goto L5f
        L69:
            java.util.Iterator r1 = r3.actionsIterator()
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LJI
            r11.LJIIIIZZ(r3, r1, r0)
            goto L5f
        L73:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r7 = r9.next()
            java.lang.String r7 = (java.lang.String) r7
            int r8 = r8 + 1
            r0 = 47
            int r2 = r7.indexOf(r0)
            if (r2 <= 0) goto La4
            java.lang.String r0 = r7.substring(r5, r2)
            java.lang.String r1 = r0.intern()
        L91:
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LIZJ
            r11.LJII(r0, r7, r3)
            if (r2 <= 0) goto L9e
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LIZLLL
            r11.LJII(r0, r1, r3)
            goto L73
        L9e:
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LJ
            r11.LJII(r0, r1, r3)
            goto L73
        La4:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = "/*"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = r7
            r7 = r0
            goto L91
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC458140Hr7.LJIJ(android.content.pm.PackageParser$Component):void");
    }

    @Override // X.AbstractC458180HrB
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public final ResolveInfo LJFF(PackageParser.IntentInfo intentInfo, int i) {
        ResolveInfo resolveInfo = new ResolveInfo();
        ComponentInfo componentInfoLJIIJ = LJIIJ(resolveInfo, intentInfo);
        if (componentInfoLJIIJ == null) {
            return null;
        }
        resolveInfo.resolvePackageName = componentInfoLJIIJ.packageName;
        resolveInfo.icon = componentInfoLJIIJ.icon;
        resolveInfo.labelRes = componentInfoLJIIJ.labelRes;
        boolean zHasCategory = false;
        resolveInfo.preferredOrder = 0;
        resolveInfo.specificIndex = 1;
        int i2 = this.LJIIIZ;
        if ((i2 & 64) != 0) {
            resolveInfo.filter = intentInfo;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            zHasCategory = intentInfo.hasCategory("android.intent.category.DEFAULT");
        }
        resolveInfo.isDefault = zHasCategory;
        resolveInfo.priority = intentInfo.getPriority();
        resolveInfo.match = i;
        return resolveInfo;
    }

    /* JADX WARN: Incorrect types in method signature: (TCP;Ljava/lang/String;)V */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(android.content.pm.PackageParser.Component r12, java.lang.String r13) {
        /*
            r11 = this;
            android.content.ComponentName r3 = r11.LJIILJJIL(r12)
            java.util.HashMap<android.content.ComponentName, CP> r0 = r11.LJII
            r0.put(r3, r12)
            X.0Hqu r1 = X.C458010Hqu.LIZIZ()
            android.content.pm.PackageParser$Package r0 = r12.owner
            java.lang.String r0 = r0.packageName
            boolean r0 = r1.LJFF(r0)
            if (r0 == 0) goto L2b
            android.content.ComponentName r2 = new android.content.ComponentName
            android.content.Context r0 = com.bytedance.mira.Mira.LIZ
            java.lang.String r1 = r0.getPackageName()
            java.lang.String r0 = r3.getClassName()
            r2.<init>(r1, r0)
            java.util.HashMap<android.content.ComponentName, CP> r0 = r11.LJIIIIZZ
            r0.put(r2, r12)
        L2b:
            java.util.ArrayList r0 = r12.intents
            if (r0 == 0) goto Lc8
            java.util.ArrayList r0 = r12.intents
            int r6 = r0.size()
            r5 = 0
            r4 = 0
        L37:
            if (r4 >= r6) goto Lc8
            java.util.ArrayList r0 = r12.intents
            java.lang.Object r3 = r0.get(r4)
            android.content.pm.PackageParser$IntentInfo r3 = (android.content.pm.PackageParser.IntentInfo) r3
            int r0 = r3.getPriority()
            if (r0 <= 0) goto L52
            java.lang.String r0 = "activity"
            boolean r0 = r0.equals(r13)
            if (r0 == 0) goto L52
            r3.setPriority(r5)
        L52:
            java.util.HashSet<F extends android.content.IntentFilter> r0 = r11.LIZ
            r0.add(r3)
            java.util.Iterator r1 = r3.schemesIterator()
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LIZIZ
            int r10 = r11.LJI(r3, r1, r0)
            java.util.Iterator r9 = r3.typesIterator()
            r8 = 0
            if (r9 != 0) goto L84
        L68:
            if (r10 != 0) goto L78
            if (r8 != 0) goto L7a
            java.util.Iterator r1 = r3.actionsIterator()
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LJFF
            r11.LJI(r3, r1, r0)
        L75:
            int r4 = r4 + 1
            goto L37
        L78:
            if (r8 == 0) goto L75
        L7a:
            java.util.Iterator r1 = r3.actionsIterator()
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LJI
            r11.LJI(r3, r1, r0)
            goto L75
        L84:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r7 = r9.next()
            java.lang.String r7 = (java.lang.String) r7
            int r8 = r8 + 1
            r0 = 47
            int r2 = r7.indexOf(r0)
            if (r2 <= 0) goto Lb5
            java.lang.String r0 = r7.substring(r5, r2)
            java.lang.String r1 = r0.intern()
        La2:
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LIZJ
            r11.LIZ(r0, r7, r3)
            if (r2 <= 0) goto Laf
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LIZLLL
            r11.LIZ(r0, r1, r3)
            goto L84
        Laf:
            java.util.HashMap<java.lang.String, F extends android.content.IntentFilter[]> r0 = r11.LJ
            r11.LIZ(r0, r1, r3)
            goto L84
        Lb5:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = "/*"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = r7
            r7 = r0
            goto La2
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC458140Hr7.LJIIIZ(android.content.pm.PackageParser$Component, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJIILLIIL(int r14, java.lang.String r15, android.content.Intent r16) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC458140Hr7.LJIILLIIL(int, java.lang.String, android.content.Intent):java.util.List");
    }

    public final List<ResolveInfo> LJIIZILJ(Intent intent, String str, List<CP> list, int i) {
        boolean z;
        HashSet hashSet = null;
        if (list == 0) {
            return null;
        }
        this.LJIIIZ = i;
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            z = true;
        } else {
            z = false;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList arrayList2 = ((PackageParser.Component) list.get(i2)).intents;
            if (arrayList2 != null && arrayList2.size() > 0) {
                PackageParser.IntentInfo[] intentInfoArrLJIILIIL = LJIILIIL(arrayList2.size());
                arrayList2.toArray(intentInfoArrLJIILIIL);
                arrayList.add(intentInfoArrLJIILIIL);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            hashSet = new HashSet();
            hashSet.addAll(categories);
        }
        String scheme = intent.getScheme();
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            LIZJ(intent, hashSet, z, str, scheme, (IntentFilter[]) arrayList.get(i3), arrayList3);
        }
        Collections.sort(arrayList3, LJIIJ);
        return arrayList3;
    }
}
