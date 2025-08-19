package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import com.dragon.reader.lib.util.log.LogHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.1Bgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215611Bgq implements IRedirectProcessor {
    public final LogHelper LIZIZ;
    public final C2215621Bgr LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedirectModelProcessor{");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2215611Bgq(C2215621Bgr c2215621Bgr) {
        this.LIZJ = c2215621Bgr;
        LogHelper logHelper = new LogHelper("ReaderLog-RedirectModelProcessor");
        this.LIZIZ = logHelper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init with ");
        sb.append(c2215621Bgr);
        logHelper.info(StringBuilderCache.release(sb));
    }

    @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
    public final boolean isRedirectTargetPage(IDragonPage iDragonPage) {
        Integer num;
        if (!(!Intrinsics.areEqual(this.LIZJ.LIZIZ, iDragonPage.getChapterId())) && (num = this.LIZJ.LIZ) != null) {
            if (num.intValue() == 1) {
                C2215641Bgt c2215641Bgt = this.LIZJ.LIZJ;
                if (c2215641Bgt == null) {
                    return false;
                }
                return new C2215651Bgu(c2215641Bgt).LIZIZ(iDragonPage);
            }
            if (num.intValue() == 2) {
                Iterator<IDragonLine> it = iDragonPage.getLineList().iterator();
                while (it.hasNext()) {
                    IDragonLine next = it.next();
                    if (next instanceof AbsMarkingLine) {
                        AbsMarkingLine absMarkingLine = (AbsMarkingLine) next;
                        new IntRange(absMarkingLine.getStartOffsetInChapter(), absMarkingLine.getEndOffsetInChapter());
                        this.LIZJ.getClass();
                    }
                }
            }
        }
        return false;
    }

    @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
    public final IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list) {
        Integer num;
        Integer numValueOf = null;
        if (!list.isEmpty() && !(!Intrinsics.areEqual(this.LIZJ.LIZIZ, list.get(0).getChapterId())) && (num = this.LIZJ.LIZ) != null) {
            if (num.intValue() == 1) {
                C2215641Bgt c2215641Bgt = this.LIZJ.LIZJ;
                if (c2215641Bgt != null) {
                    IDragonPage iDragonPageLIZ = new C2215651Bgu(c2215641Bgt).LIZ(list, false);
                    LogHelper logHelper = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("type:");
                    sb.append(this.LIZJ.LIZ);
                    sb.append(" 定位到第");
                    if (iDragonPageLIZ != null) {
                        numValueOf = Integer.valueOf(iDragonPageLIZ.getIndex());
                    }
                    sb.append(numValueOf);
                    sb.append("页.");
                    logHelper.info(StringBuilderCache.release(sb));
                    return iDragonPageLIZ;
                }
            } else if (num.intValue() == 2) {
                Iterator<? extends IDragonPage> it = list.iterator();
                while (it.hasNext()) {
                    Iterator<IDragonLine> it2 = it.next().getLineList().iterator();
                    while (it2.hasNext()) {
                        IDragonLine next = it2.next();
                        if (next instanceof AbsMarkingLine) {
                            AbsMarkingLine absMarkingLine = (AbsMarkingLine) next;
                            new IntRange(absMarkingLine.getStartOffsetInChapter(), absMarkingLine.getEndOffsetInChapter());
                            this.LIZJ.getClass();
                        }
                    }
                }
                LogHelper logHelper2 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("type:");
                sb2.append(this.LIZJ.LIZ);
                sb2.append(" 定位到第");
                sb2.append((Object) null);
                sb2.append((char) 39029);
                logHelper2.info(StringBuilderCache.release(sb2));
                return null;
            }
        }
        return null;
    }
}
