package X;

import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.ProducerContext;

/* renamed from: X.0zCw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1891310zCw extends FetchState {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public final long LIZLLL;
    public String LJ;
    public Runnable LJFF;
    public int LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;

    public C1891310zCw(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        super(consumer, producerContext);
        if (consumer instanceof C1887500z6n) {
            if (((C1887500z6n) consumer).getTempEncodedImage() != null) {
                this.LIZLLL = r3.getTempEncodedImage().getSize();
            }
        }
    }
}
