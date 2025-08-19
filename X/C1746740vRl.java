package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImTyperWriterNew;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0vRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746740vRl {
    public int LIZJ;
    public int LIZLLL;
    public Long LJ;
    public final /* synthetic */ C1746720vRj LJI;
    public ImTyperWriterNew LIZ = new ImTyperWriterNew();
    public int LIZIZ = 0;
    public long LJFF = StreamRepository.LIZ;

    public final int LIZLLL() {
        PlogStreamContent plogStreamContent;
        String streamString;
        Integer numValueOf;
        List<PlogElement> list = this.LJI.LJFF;
        ArrayList arrayList = new ArrayList();
        Iterator<PlogElement> it = list.iterator();
        while (it.hasNext()) {
            PlogItemBaseContent realContent = it.next().getRealContent();
            if ((realContent instanceof PlogStreamContent) && (plogStreamContent = (PlogStreamContent) realContent) != null && (streamString = plogStreamContent.getStreamString()) != null && (numValueOf = Integer.valueOf(streamString.length())) != null) {
                arrayList.add(numValueOf);
            }
        }
        return CollectionsKt___CollectionsKt.sumOfInt(arrayList);
    }

    public final void LIZ() {
        PlogStreamContent plogStreamContent;
        int iNextIndex;
        if (this.LIZIZ == 3) {
            return;
        }
        if (this.LJI.LJIIIIZZ()) {
            int i = this.LIZJ;
            ArrayList arrayList = (ArrayList) this.LJI.LJFF;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (((PlogElement) listIterator.previous()).isStreamElement()) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            if (i == iNextIndex) {
                return;
            }
        }
        Iterator it = CollectionsKt___CollectionsKt.withIndex(this.LJI.LJFF).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IndexedValue indexedValue = (IndexedValue) it.next();
            if (indexedValue.getIndex() > this.LIZJ && ((PlogElement) indexedValue.getValue()).isStreamElement()) {
                int index = indexedValue.getIndex();
                PlogElement plogElement = (PlogElement) indexedValue.getValue();
                if (plogElement != null && index >= 0) {
                    PlogItemBaseContent realContent = plogElement.getRealContent();
                    if ((realContent instanceof PlogStreamContent) && (plogStreamContent = (PlogStreamContent) realContent) != null) {
                        this.LIZJ = index;
                        this.LIZ = new ImTyperWriterNew();
                        LIZIZ(plogStreamContent);
                        return;
                    }
                    return;
                }
            }
        }
        this.LIZIZ = 1;
    }

    public final void LIZJ() {
        PlogStreamContent plogStreamContent;
        PlogStreamContent plogStreamContent2;
        if (this.LIZIZ == 3) {
            return;
        }
        Long l = this.LJ;
        boolean zLJIIIIZZ = true;
        if (l == null) {
            this.LJ = Long.valueOf(System.currentTimeMillis());
            this.LIZLLL = LIZLLL();
            this.LJFF = StreamRepository.LIZ;
        } else {
            long jLongValue = l.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iLIZLLL = LIZLLL() - this.LIZLLL;
            if (iLIZLLL >= 1 && jCurrentTimeMillis > jLongValue) {
                this.LJFF = RangesKt___RangesKt.coerceIn((jCurrentTimeMillis - jLongValue) / iLIZLLL, StreamRepository.LIZIZ, StreamRepository.LIZJ);
            } else {
                this.LJFF = StreamRepository.LIZ;
            }
        }
        int size = ((ArrayList) this.LJI.LJFF).size() - 1;
        int i = this.LIZJ;
        String str = "";
        PlogItemBaseContent realContent = null;
        if (size > i) {
            if (this.LIZIZ == 1) {
                List<PlogElement> list = this.LJI.LJFF;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (i2 > this.LIZJ) {
                        arrayList.add(next);
                    }
                    i2 = i3;
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((PlogElement) next2).isStreamElement()) {
                        if (next2 != null) {
                            this.LIZIZ = 2;
                            LIZ();
                            return;
                        }
                    }
                }
                this.LJI.LIZJ.onNext(new C780340UcX("", this.LIZJ, true, true));
                return;
            }
            PlogElement plogElement = (PlogElement) CollectionsKt___CollectionsKt.getOrNull(this.LJI.LJFF, i);
            if (plogElement != null) {
                realContent = plogElement.getRealContent();
            }
            if ((realContent instanceof PlogStreamContent) && (plogStreamContent2 = (PlogStreamContent) realContent) != null) {
                ImTyperWriterNew imTyperWriterNew = this.LIZ;
                Message message = this.LJI.LIZ;
                String streamString = plogStreamContent2.getStreamString();
                if (streamString != null) {
                    str = streamString;
                }
                imTyperWriterNew.LIZIZ(message, str, true, 1, Long.valueOf(this.LJFF));
                return;
            }
            return;
        }
        int size2 = ((ArrayList) this.LJI.LJFF).size() - 1;
        int i4 = this.LIZJ;
        if (size2 == i4) {
            PlogElement plogElement2 = (PlogElement) CollectionsKt___CollectionsKt.getOrNull(this.LJI.LJFF, i4);
            if (plogElement2 != null) {
                realContent = plogElement2.getRealContent();
            }
            if ((realContent instanceof PlogStreamContent) && (plogStreamContent = (PlogStreamContent) realContent) != null) {
                ImTyperWriterNew imTyperWriterNew2 = this.LIZ;
                Message message2 = this.LJI.LIZ;
                String streamString2 = plogStreamContent.getStreamString();
                if (streamString2 != null) {
                    str = streamString2;
                }
                if (this.LIZJ >= ((ArrayList) this.LJI.LJFF).size() - 1) {
                    zLJIIIIZZ = this.LJI.LJIIIIZZ();
                }
                imTyperWriterNew2.LIZIZ(message2, str, zLJIIIIZZ, 1, Long.valueOf(this.LJFF));
            }
        }
    }

    public C1746740vRl(C1746720vRj c1746720vRj) {
        this.LJI = c1746720vRj;
    }

    public final void LIZIZ(PlogStreamContent plogStreamContent) {
        boolean zLJIIIIZZ;
        this.LIZ.LIZLLL(this.LJI.LIZ);
        ImTyperWriterNew imTyperWriterNew = this.LIZ;
        final C1746720vRj c1746720vRj = this.LJI;
        imTyperWriterNew.LIZJ(c1746720vRj.LIZ, new InterfaceC1746860vRx() { // from class: X.0vRo
            @Override // X.InterfaceC1746860vRx
            public final void LIZ() {
            }

            @Override // X.InterfaceC1746860vRx
            public final void LIZIZ() {
                c1746720vRj.LIZJ.onComplete();
            }

            @Override // X.InterfaceC1746860vRx
            public final void LIZJ() {
                c1746720vRj.LJIIIZ.onNext(1);
            }

            @Override // X.InterfaceC1746860vRx
            public final void LIZLLL(String resultText, boolean z) {
                Intrinsics.checkNotNullParameter(resultText, "resultText");
                c1746720vRj.LIZJ.onNext(new C780340UcX(resultText, this.LIZJ, z, false));
                if (z) {
                    this.LIZ();
                }
            }
        });
        ImTyperWriterNew imTyperWriterNew2 = this.LIZ;
        Message message = this.LJI.LIZ;
        String streamString = plogStreamContent.getStreamString();
        if (streamString == null) {
            streamString = "";
        }
        if (this.LIZJ < ((ArrayList) this.LJI.LJFF).size() - 1) {
            zLJIIIIZZ = true;
        } else {
            zLJIIIIZZ = this.LJI.LJIIIIZZ();
        }
        imTyperWriterNew2.LIZIZ(message, streamString, zLJIIIIZZ, 0, Long.valueOf(this.LJFF));
        this.LIZ.LIZ(this.LJI.LIZ);
    }
}
