package X;

import android.util.Pair;
import com.dragon.reader.lib.pager.OnFrameFirstFinalListener;
import com.dragon.reader.lib.pager.ReaderTurnPageDelegate;
import java.util.Iterator;

/* renamed from: X.1Bit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2216881Bit implements OnFrameFirstFinalListener {
    public final /* synthetic */ ReaderTurnPageDelegate LIZ;

    @Override // com.dragon.reader.lib.pager.OnFrameFirstFinalListener
    public final boolean onFinalScroll() {
        Iterator<Pair<Integer, OnFrameFirstFinalListener>> it = this.LIZ.firstFinalListenersFromOuter.iterator();
        while (it.hasNext() && !((OnFrameFirstFinalListener) it.next().second).onFinalScroll()) {
        }
        return false;
    }

    @Override // com.dragon.reader.lib.pager.OnFrameFirstFinalListener
    public final boolean onFirstScroll() {
        Iterator<Pair<Integer, OnFrameFirstFinalListener>> it = this.LIZ.firstFinalListenersFromOuter.iterator();
        while (it.hasNext() && !((OnFrameFirstFinalListener) it.next().second).onFirstScroll()) {
        }
        return false;
    }

    @Override // com.dragon.reader.lib.pager.OnFrameFirstFinalListener
    public final boolean unlinkFinalScroll() {
        Iterator<Pair<Integer, OnFrameFirstFinalListener>> it = this.LIZ.firstFinalListenersFromOuter.iterator();
        while (it.hasNext() && !((OnFrameFirstFinalListener) it.next().second).unlinkFinalScroll()) {
        }
        return false;
    }

    @Override // com.dragon.reader.lib.pager.OnFrameFirstFinalListener
    public final boolean unlinkFirstScroll() {
        Iterator<Pair<Integer, OnFrameFirstFinalListener>> it = this.LIZ.firstFinalListenersFromOuter.iterator();
        while (it.hasNext() && !((OnFrameFirstFinalListener) it.next().second).unlinkFirstScroll()) {
        }
        return false;
    }

    public C2216881Bit(ReaderTurnPageDelegate readerTurnPageDelegate) {
        this.LIZ = readerTurnPageDelegate;
    }
}
