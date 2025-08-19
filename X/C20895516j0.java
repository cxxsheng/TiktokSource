package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.LinkState;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16j0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C20895516j0 {
    public final MutableLiveData<LinkState> a;
    public Boolean b;
    public Integer c;
    public Long d;
    public String e;
    public Map<String, String> f;
    public boolean g;
    public boolean h;
    public DoubleRematchType i;
    public final C20910016lL j;

    public C20895516j0(InterfaceC20900716jq context, InterfaceC1487320ohL roomService, InterfaceC20897816jN internalLinkService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(internalLinkService, "internalLinkService");
        this.a = new MutableLiveData<>();
        this.i = DoubleRematchType.None;
        this.j = new C20910016lL(context, true, (IRoom) roomService.getRoomContext().sF0(), internalLinkService);
    }
}
