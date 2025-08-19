package X;

import com.ss.android.videoshop.event.IVideoLayerEvent;
import com.ss.android.videoshop.layer.ILayerHost;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.18kM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21413518kM extends BaseVideoLayer implements InterfaceC21413618kN {
    public final boolean a;
    public boolean b;
    public final List<Integer> c = new ArrayList();
    public final List<IVideoLayerEvent> d = new ArrayList();

    public AbstractC21413518kM() {
        this.a = true;
        this.a = true;
    }

    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.ss.android.videoshop.layer.ILayer
    public final void onRegister(ILayerHost iLayerHost) {
        if (!this.a) {
            super.onRegister(iLayerHost);
        } else {
            setHost(iLayerHost);
            this.mLayerStateInquirer = createLayerStateInquirer();
        }
    }

    @Override // X.InterfaceC21413618kN
    public final boolean LIZIZ(IVideoLayerEvent iVideoLayerEvent) {
        if (!this.b && this.a) {
            if (iVideoLayerEvent == null) {
                return false;
            }
            if (((ArrayList) this.c).contains(Integer.valueOf(iVideoLayerEvent.getType()))) {
                if (!this.b && this.a) {
                    addViews();
                    this.b = true;
                }
                Iterator it = ((ArrayList) this.d).iterator();
                while (it.hasNext()) {
                    handleVideoEvent((IVideoLayerEvent) it.next());
                }
                return handleVideoEvent(iVideoLayerEvent);
            }
            if (getSupportEvents().contains(Integer.valueOf(iVideoLayerEvent.getType()))) {
                ((ArrayList) this.d).add(iVideoLayerEvent);
            }
            return false;
        }
        return handleVideoEvent(iVideoLayerEvent);
    }
}
