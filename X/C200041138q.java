package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.ml.impl.place_recognition.SmartPlaceRecognitionConfig;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;

/* renamed from: X.138q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200041138q extends SmartService implements InterfaceC19936012sd {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4081t = 0;
    public boolean e;
    public SmartPlaceRecognitionConfig f;
    public SmartService g;
    public long h;
    public int i;
    public long j;
    public String k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public float[] f4082m;
    public long n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public C200041138q() {
        super("smart_place_recognition_service");
        this.k = GeckoXAdapter.INVALID_BUCKET_ID;
        this.l = -1L;
        this.n = 5000L;
        this.o = 50;
        this.p = 150;
        this.r = 50;
        this.s = 150;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x01be  */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r18, X.C19948512ue r19) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C200041138q.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }
}
