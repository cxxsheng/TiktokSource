package X;

import com.ss.bytedance.ies.videoclip.api.configuration.IESVideoClipAudioProcessorNode;

/* renamed from: X.0Poi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660490Poi implements IESVideoClipAudioProcessorNode {
    public final C660500Poj LIZ = new C660500Poj();

    @Override // com.ss.bytedance.ies.videoclip.api.configuration.IESVideoClipAudioProcessorNode
    public final String getIdentifier() {
        return "VoiceAudioEffect";
    }

    @Override // com.ss.bytedance.ies.videoclip.api.configuration.IESVideoClipAudioProcessorNode
    public final IESVideoClipAudioProcessorNode.IESVideoClipAudioProcessorEffect createAudioProcessor() {
        return this.LIZ;
    }
}
