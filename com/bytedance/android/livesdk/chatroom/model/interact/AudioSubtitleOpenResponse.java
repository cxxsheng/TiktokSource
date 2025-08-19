package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C0AHQ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2506209lB;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_profit.AudioSubtitleOpenResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AudioSubtitleOpenResponse extends FlexModelBase<IAudioSubtitleOpenResponse> implements IAudioSubtitleOpenResponse, InterfaceC2508409lX, C07WH {
    public static final C2506209lB Companion = new Object() { // from class: X.09lB
    };
    public static final InterfaceC21248117ym<AudioSubtitleOpenResponse> META;
    public static final InterfaceC21252217zR meta_version_id;
    public final C0AHQ versionId$delegate;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioSubtitleOpenResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleOpenResponse
    public long getVersionId() {
        return ((Long) getDataNode().get(meta_version_id, 0L)).longValue();
    }

    public void setVersionId(long j) {
        getDataNode().set(meta_version_id, Long.valueOf(j));
    }

    public AudioSubtitleOpenResponse() {
        super(IAudioSubtitleOpenResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09lB] */
    static {
        C21247917yk c21247917yk = new C21247917yk("version_id", 1, C0A2Z.LIZJ, null);
        meta_version_id = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AudioSubtitleOpenResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.AudioSubtitleOpenResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(AudioSubtitleOpenResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
