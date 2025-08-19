package Y;

import X.C2198221Att;
import X.C2198281Atz;
import X.C2198381Au9;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class AActionS420S0200000_46 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$1(AActionS420S0200000_46 aActionS420S0200000_46) {
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aActionS420S0200000_46.l0).element;
        if (disposable != null) {
            ((CommerceInfoRepo) aActionS420S0200000_46.l1).LJ.delete(disposable);
        }
    }

    public static final void run$0(AActionS420S0200000_46 aActionS420S0200000_46) {
        ArrayList<Sentence> arrayList = ((C2198221Att) aActionS420S0200000_46.l0).LIZIZ;
        for (Map.Entry entry : ((Map) aActionS420S0200000_46.l1).entrySet()) {
            entry.getKey();
            ArrayList<Sentence> arrayList2 = ((C2198221Att) entry.getValue()).LIZIZ;
            Iterator<Sentence> it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (CollectionsKt___CollectionsKt.getOrNull(arrayList2, i) == null) {
                    RenamedLruCache<String, C2198281Atz> renamedLruCache = C2198381Au9.LIZ;
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS420S0200000_46(Ref.ObjectRef objectRef, Ref.ObjectRef<Disposable> objectRef2, CommerceInfoRepo commerceInfoRepo) {
        this.$t = commerceInfoRepo;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    public AActionS420S0200000_46(TrackPlayable trackPlayable, C2198221Att c2198221Att, RenamedArrayMap renamedArrayMap, int i) {
        this.$t = i;
        this.l0 = c2198221Att;
        this.l1 = renamedArrayMap;
    }
}
