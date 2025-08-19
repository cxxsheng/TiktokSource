package X;

import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.simkit.model.builder.Builder;
import com.ss.android.ugc.aweme.simkit.model.builder.DashItemBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimPlayTokenAuth;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.13hQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20121313hQ implements InterfaceC20076613aD {
    public final /* synthetic */ List a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Builder c;

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ long LIZJ() {
        return 0L;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ void LIZLLL() {
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ float getAspectRatio() {
        return 0.0f;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String getAwemeId() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String getSubTag() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final String getKey() {
        return this.c.simDataBuilder.sourceID;
    }

    @Override // X.InterfaceC20076613aD
    public final String getRatio() {
        return this.c.simDataBuilder.ratio;
    }

    @Override // X.InterfaceC20076613aD
    public final List<JsonElement> LIZ() {
        PlayerOptionsBuilder playerOptionsBuilder = this.c.simDataBuilder.mPlayOptionsBuilder;
        if (playerOptionsBuilder == null) {
            return null;
        }
        return playerOptionsBuilder.videoThumbs;
    }

    @Override // X.InterfaceC20076613aD
    public final String LIZIZ() {
        PlayerOptionsBuilder playerOptionsBuilder = this.c.simDataBuilder.mPlayOptionsBuilder;
        if (playerOptionsBuilder == null) {
            return null;
        }
        return playerOptionsBuilder.logLabel;
    }

    @Override // X.InterfaceC20076613aD
    public final C13ZW LJ() {
        PlayerOptionsBuilder playerOptionsBuilder = this.c.simDataBuilder.mPlayOptionsBuilder;
        if (playerOptionsBuilder == null) {
            return null;
        }
        return playerOptionsBuilder.playerOptions;
    }

    @Override // X.InterfaceC20076613aD
    public final HashMap<String, Object> LJFF() {
        PlayerOptionsBuilder playerOptionsBuilder = this.c.simDataBuilder.mPlayOptionsBuilder;
        if (playerOptionsBuilder == null) {
            return null;
        }
        return playerOptionsBuilder.playerOptions.LJIIJ;
    }

    @Override // X.InterfaceC20076613aD
    public final List<InterfaceC20079613ah> LJI() {
        if (this.b.size() > 0) {
            return this.b;
        }
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final String LJII() {
        PlayerOptionsBuilder playerOptionsBuilder = this.c.simDataBuilder.mPlayOptionsBuilder;
        if (playerOptionsBuilder != null) {
            return playerOptionsBuilder.meta;
        }
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final List<InterfaceC20079613ah> LJIIIIZZ() {
        if (this.a.size() > 0) {
            return this.a;
        }
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final long getDuration() {
        PlayerOptionsBuilder playerOptionsBuilder = this.c.simDataBuilder.mPlayOptionsBuilder;
        if (playerOptionsBuilder != null) {
            return playerOptionsBuilder.duration;
        }
        return 0L;
    }

    @Override // X.InterfaceC20076613aD
    public final InterfaceC20084013bP getVideoModel() {
        SimDashVideoInfo simDashVideoInfo;
        DashItemBuilder dashItemBuilder = this.c.simDataBuilder.mDashItemBuilder;
        if (dashItemBuilder != null && (simDashVideoInfo = dashItemBuilder.dashVideoInfo) != null && simDashVideoInfo.isValid()) {
            return new InterfaceC20084013bP() { // from class: X.13hR
                @Override // X.InterfaceC20084013bP
                public final SimPlayTokenAuth LIZJ() {
                    return null;
                }

                @Override // X.InterfaceC20084013bP
                public final List<JsonElement> LIZ() {
                    PlayerOptionsBuilder playerOptionsBuilder = this.LIZ.c.simDataBuilder.mPlayOptionsBuilder;
                    if (playerOptionsBuilder == null) {
                        return null;
                    }
                    return playerOptionsBuilder.videoThumbs;
                }

                @Override // X.InterfaceC20084013bP
                public final SimDashVideoInfo LIZIZ() {
                    return this.LIZ.c.simDataBuilder.mDashItemBuilder.dashVideoInfo;
                }
            };
        }
        return null;
    }

    public C20121313hQ(Builder builder, List list, List list2) {
        this.c = builder;
        this.a = list;
        this.b = list2;
    }
}
