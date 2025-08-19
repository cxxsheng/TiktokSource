package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.ttm.player.AudioProcessor;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: X.13Wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20065413Wf extends C20049813Qf {
    public C20065413Wf(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> map) {
        C13XJ player;
        PrepareData prepareData = (PrepareData) C20049913Qg.LIZ("header_prepare_data", map);
        if (prepareData != null && prepareData.LJZL.LJI && (player = this.b.getPlayer()) != null) {
            player.setIntOption(371, 0);
        }
    }

    public final void LJFF(final InterfaceC20065613Wh interfaceC20065613Wh) {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        final String sourceId = this.b.getSourceId();
        if (interfaceC20065613Wh != null) {
            if (interfaceC20065613Wh.LIZ(sourceId) || !PlayerSettingCenter.isEnableAudioProcessorOpt().booleanValue()) {
                player.setAudioProcessor(new AudioProcessor() { // from class: X.13Wg
                    @Override // com.ss.ttm.player.AudioProcessor
                    public final void audioClose() {
                        interfaceC20065613Wh.LIZJ(sourceId);
                    }

                    @Override // com.ss.ttm.player.AudioProcessor
                    public final void audioRelease(int i) {
                        interfaceC20065613Wh.LIZLLL();
                    }

                    @Override // com.ss.ttm.player.AudioProcessor
                    public final void audioProcess(ByteBuffer[] byteBufferArr, int i, long j) {
                        interfaceC20065613Wh.LJ(sourceId, byteBufferArr, i, j);
                    }

                    @Override // com.ss.ttm.player.AudioProcessor
                    public final void audioOpen(int i, int i2, int i3, int i4) {
                        interfaceC20065613Wh.LIZIZ(i, i2, i3, i4, sourceId);
                    }
                });
                return;
            }
            return;
        }
        player.setAudioProcessor(null);
    }
}
