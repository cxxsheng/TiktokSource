package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.0YYD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YYD {
    @JvmStatic
    public static String LIZ(Object obj) {
        if (obj == null) {
            return "null";
        }
        return "debugDisabled";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f2  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C898510Z6o r7) {
        /*
            if (r7 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "ft_stagger_dual_column"
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings.LIZIZ(r0)
            r0 = r0 ^ 1
            if (r0 != 0) goto Le
            return
        Le:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig r6 = r7.c
            r5 = 0
            if (r6 == 0) goto Lf5
            com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig r4 = r6.getGlobalDoodleConfig()
            if (r4 == 0) goto Lf6
            int r0 = r4.getDoubleColumnLayoutType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L21:
            java.util.concurrent.CopyOnWriteArrayList r2 = r7.getBusinessData()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[markDoubleColumnStagger] size:"
            r1.append(r0)
            if (r2 == 0) goto Lf2
            int r0 = r2.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L38:
            r1.append(r0)
            java.lang.String r0 = " doubleColumnLayoutType:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " commonBusinessConfig:"
            r1.append(r0)
            if (r6 == 0) goto Lef
            int r0 = r6.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L52:
            r1.append(r0)
            java.lang.String r0 = " globalDoodleConfig:"
            r1.append(r0)
            if (r4 == 0) goto Lec
            int r0 = r4.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L64:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r3 == 0) goto Lf9
            if (r2 == 0) goto Lf9
            int r0 = r2.size()
            if (r0 <= 0) goto Lf9
            java.util.Iterator r4 = r2.iterator()
        L78:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lf9
            java.lang.Object r2 = r4.next()
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r2 = (com.ss.ugc.android.cachalot.core.model.BusinessDataItem) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[markDoubleColumnStagger]  "
            r1.append(r0)
            if (r2 == 0) goto Lea
            java.lang.Object r0 = r2.getData()
        L93:
            java.lang.String r0 = LIZ(r0)
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 == 0) goto Le8
            java.lang.Object r2 = r2.getData()
        La3:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed
            r1 = -1
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r2 = (com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed) r2
            int r0 = r2.getDoubleColumnLayoutType()
            if (r0 != r1) goto L78
            int r0 = r3.intValue()
            r2.setDoubleColumnLayoutType(r0)
            goto L78
        Lb8:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            if (r0 == 0) goto Lcc
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r2 = (com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData) r2
            int r0 = r2.getDoubleColumnLayoutType()
            if (r0 != r1) goto L78
            int r0 = r3.intValue()
            r2.setDoubleColumnLayoutType(r0)
            goto L78
        Lcc:
            if (r2 == 0) goto Le6
            java.lang.Class r0 = r2.getClass()
            java.lang.String r2 = r0.getSimpleName()
        Ld6:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[handleDoubleColumnStagger] illegal businessDataItem.data:"
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L78
        Le6:
            r2 = r5
            goto Ld6
        Le8:
            r2 = r5
            goto La3
        Lea:
            r0 = r5
            goto L93
        Lec:
            r0 = r5
            goto L64
        Lef:
            r0 = r5
            goto L52
        Lf2:
            r0 = r5
            goto L38
        Lf5:
            r4 = r5
        Lf6:
            r3 = r5
            goto L21
        Lf9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YYD.LIZIZ(X.0Z6o):void");
    }
}
