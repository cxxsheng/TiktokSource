package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1IEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2384181IEr extends InterfaceC2202891B3k {
    List<PadElementPacker> LIZ();

    List<ICardTransformer> LIZJ();

    InterfaceC2384161IEp LIZLLL();

    void LJFF(InterfaceC2384161IEp interfaceC2384161IEp, ArrayList<Aweme> arrayList, List<? extends PadElementPacker> list);

    void LJII(ArrayList<Aweme> arrayList);

    List<Aweme> LJIIJ();

    void LJIIL(boolean z);

    void LJIILIIL(ArrayList<Aweme> arrayList);

    boolean LJIILJJIL();

    void LJIILL(InterfaceC2384161IEp interfaceC2384161IEp);

    MLVideoChannelType getType();
}
