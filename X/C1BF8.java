package X;

import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.inflate.NitaFullInflaterOpt;

/* renamed from: X.1BF8, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1BF8 extends AbsGlobalNitaView {
    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        if (PhotosFlowPageOpenOpt3AB.LIZ.getNitaPreloadInflateOpt() && NitaFullInflaterOpt.LIZ()) {
            return NitaFullInflaterFactory.INSTANCE;
        }
        return super.viewFactory();
    }
}
