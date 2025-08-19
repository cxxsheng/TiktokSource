package X;

import com.GlobalProxyLancet;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.filecache.strategy.CleanStrategyBuilder$deleteEmptyDir$1;
import com.bytedance.oscar.filecache.strategy.CleanStrategyBuilder$deleteFile$3$2;
import com.bytedance.oscar.filecache.strategy.TriggerType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.1BpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220921BpP {
    public static final /* synthetic */ int LIZ = 0;

    public static C02RA LIZIZ(TriggerType triggerType, int i, boolean z, int i2) {
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return LIZ(triggerType, 0L, i, 0L, false, z2, 10);
    }

    public static C02RA LIZJ(TriggerType triggerType, long j, boolean z, int i) {
        boolean z2 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        return LIZ(triggerType, 0L, 0, j, false, z2, 6);
    }

    public static C02RA LIZLLL(TriggerType triggerType, long j, boolean z, int i) {
        boolean z2 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        return LIZ(triggerType, j, 0, 0L, false, z2, 12);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.02RA] */
    public static C02RA LIZ(final TriggerType triggerType, long j, int i, long j2, boolean z, boolean z2, int i2) {
        final boolean z3 = z2;
        final long j3 = j2;
        final int i3 = i;
        final boolean z4 = z;
        final long j4 = j;
        if ((i2 & 2) != 0) {
            j4 = Long.MAX_VALUE;
        }
        if ((i2 & 4) != 0) {
            i3 = UserPublishActiveness.INVALID_VALUE;
        }
        if ((i2 & 8) != 0) {
            j3 = Long.MAX_VALUE;
        }
        if ((i2 & 16) != 0) {
            z4 = false;
        }
        if ((i2 & 32) != 0) {
            z3 = false;
        }
        return new AbstractC372720Ecd(triggerType) { // from class: X.02RA
            @Override // X.AbstractC372720Ecd
            public final Unit LIZ(String str) {
                long j5;
                final long j6 = j4;
                final int i4 = i3;
                final long j7 = j3;
                boolean z5 = z3;
                final ArrayList arrayList = new ArrayList();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = 0L;
                Sequence<File> sequenceLIZJ = FileExtensionKt.LIZJ(new File(str), z5);
                if (j6 < Long.MAX_VALUE) {
                    sequenceLIZJ = SequencesKt___SequencesKt.filter(sequenceLIZJ, new Function1<File, Boolean>() { // from class: com.bytedance.oscar.filecache.strategy.CleanStrategyBuilder$deleteFile$$inlined$let$lambda$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(File file) {
                            boolean z6;
                            File file2 = file;
                            if (jCurrentTimeMillis - file2.lastModified() >= j6) {
                                arrayList.add(file2);
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            return Boolean.valueOf(z6);
                        }
                    });
                    j5 = Long.MAX_VALUE;
                } else {
                    j5 = Long.MAX_VALUE;
                }
                if (j7 < j5) {
                    sequenceLIZJ = SequencesKt___SequencesKt.filter(sequenceLIZJ, new Function1<File, Boolean>() { // from class: com.bytedance.oscar.filecache.strategy.CleanStrategyBuilder$deleteFile$$inlined$let$lambda$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(File file) {
                            boolean z6;
                            File file2 = file;
                            long length = file2.length();
                            Ref.LongRef longRef2 = longRef;
                            long j8 = longRef2.element;
                            if (j8 + length > j7) {
                                arrayList.add(file2);
                                z6 = false;
                            } else {
                                longRef2.element = j8 + length;
                                z6 = true;
                            }
                            return Boolean.valueOf(z6);
                        }
                    });
                }
                if (i4 < Integer.MAX_VALUE) {
                    sequenceLIZJ = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.withIndex(sequenceLIZJ), new Function1<IndexedValue<? extends File>, Boolean>() { // from class: com.bytedance.oscar.filecache.strategy.CleanStrategyBuilder$deleteFile$$inlined$let$lambda$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(IndexedValue<? extends File> indexedValue) {
                            boolean z6;
                            IndexedValue<? extends File> indexedValue2 = indexedValue;
                            int index = indexedValue2.getIndex();
                            File value = indexedValue2.getValue();
                            if (index >= i4) {
                                arrayList.add(value);
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            return Boolean.valueOf(z6);
                        }
                    }), (CleanStrategyBuilder$deleteFile$3$2) new Function1<IndexedValue<? extends File>, File>() { // from class: com.bytedance.oscar.filecache.strategy.CleanStrategyBuilder$deleteFile$3$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ File invoke(IndexedValue<? extends File> indexedValue) {
                            return indexedValue.getValue();
                        }
                    });
                }
                SequencesKt___SequencesKt.count(sequenceLIZJ);
                if (z5) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        FilesKt__UtilsKt.deleteRecursively((File) it.next());
                    }
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) it2.next());
                    }
                }
                if (z4) {
                    Iterator it3 = SequencesKt___SequencesKt.filter(FilesKt__FileTreeWalkKt.walk$default(new File(str), null, 1, null), (CleanStrategyBuilder$deleteEmptyDir$1) new Function1<File, Boolean>() { // from class: com.bytedance.oscar.filecache.strategy.CleanStrategyBuilder$deleteEmptyDir$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(File file) {
                            File[] fileArrListFiles;
                            File file2 = file;
                            boolean z6 = false;
                            if (file2.isDirectory() && ((fileArrListFiles = file2.listFiles()) == null || Integer.valueOf(fileArrListFiles.length).equals(0))) {
                                z6 = true;
                            }
                            return Boolean.valueOf(z6);
                        }
                    }).iterator();
                    while (it3.hasNext()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) it3.next());
                    }
                }
                return Unit.INSTANCE;
            }
        };
    }
}
