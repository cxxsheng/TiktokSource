package X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114440ezv extends WeakReference<InterfaceC1114450ezw> implements InterfaceC20076613aD {
    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ List LIZ() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ long LIZJ() {
        return 0L;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ void LIZLLL() {
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ C13ZW LJ() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ HashMap LJFF() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ List LJI() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String LJII() {
        return null;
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
    public final long getDuration() {
        return 0L;
    }

    @Override // X.InterfaceC20076613aD
    public final String getRatio() {
        return "";
    }

    @Override // X.InterfaceC20076613aD
    public final String getSubTag() {
        return "music_view_holder";
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ InterfaceC20084013bP getVideoModel() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final String getKey() {
        return LJIIIZ();
    }

    @Override // X.InterfaceC20076613aD
    public final List<InterfaceC20079613ah> LJIIIIZZ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC20079613ah() { // from class: X.0eiO
            @Override // X.InterfaceC20079613ah
            public final int LIZ() {
                return 0;
            }

            @Override // X.InterfaceC20079613ah
            public final int getBitRate() {
                return 0;
            }

            @Override // X.InterfaceC20079613ah
            public final /* synthetic */ String getGearName() {
                return "";
            }

            @Override // X.InterfaceC20079613ah
            public final /* synthetic */ int getHeight() {
                return 0;
            }

            @Override // X.InterfaceC20079613ah
            public final /* synthetic */ int getQualityType() {
                return 0;
            }

            @Override // X.InterfaceC20079613ah
            public final long getSize() {
                return 0L;
            }

            @Override // X.InterfaceC20079613ah
            public final /* synthetic */ void getUri() {
            }

            @Override // X.InterfaceC20079613ah
            public final /* synthetic */ int getWidth() {
                return 0;
            }

            @Override // X.InterfaceC20079613ah
            public final String LIZIZ() {
                return String.valueOf(this.LIZ.LJIIIZ().hashCode());
            }

            @Override // X.InterfaceC20079613ah
            public final String getKey() {
                return String.valueOf(this.LIZ.LJIIIZ().hashCode());
            }

            @Override // X.InterfaceC20079613ah
            public final List<String> getUrls() {
                return CollectionsKt__CollectionsKt.mutableListOf(this.LIZ.LJIIIZ());
            }
        });
    }

    public final String LJIIIZ() {
        String musicURL;
        InterfaceC1114450ezw interfaceC1114450ezw = get();
        if (interfaceC1114450ezw == null || (musicURL = interfaceC1114450ezw.getMusicURL()) == null) {
            return "";
        }
        return musicURL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114440ezv(InterfaceC1114450ezw holder) {
        super(holder);
        Intrinsics.checkNotNullParameter(holder, "holder");
    }
}
