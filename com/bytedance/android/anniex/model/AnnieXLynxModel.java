package com.bytedance.android.anniex.model;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLynxModel {
    public final String LIZ;
    public final Uri LIZIZ;
    public final String LIZJ;
    public final TemplateData LIZLLL;
    public final Object LJ;
    public final LynxViewBuilderParams LJFF;
    public final String LJI;
    public final TemplateData LJII;
    public final ComparableByteArray LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final SSRHydrateConfig LJIIJJI;
    public final String LJIIL;
    public final boolean LJIILIIL;
    public final CompactConfig LJIILJJIL;
    public boolean LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnieXLynxModel)) {
            return false;
        }
        AnnieXLynxModel annieXLynxModel = (AnnieXLynxModel) obj;
        return Intrinsics.areEqual(this.LIZ, annieXLynxModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, annieXLynxModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, annieXLynxModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, annieXLynxModel.LIZLLL) && Intrinsics.areEqual(this.LJ, annieXLynxModel.LJ) && Intrinsics.areEqual(this.LJFF, annieXLynxModel.LJFF) && Intrinsics.areEqual(this.LJI, annieXLynxModel.LJI) && Intrinsics.areEqual(this.LJII, annieXLynxModel.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, annieXLynxModel.LJIIIIZZ) && this.LJIIIZ == annieXLynxModel.LJIIIZ && this.LJIIJ == annieXLynxModel.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, annieXLynxModel.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, annieXLynxModel.LJIIL) && this.LJIILIIL == annieXLynxModel.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, annieXLynxModel.LJIILJJIL);
    }

    public int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        TemplateData templateData = this.LIZLLL;
        int iHashCode2 = (iHashCode + (templateData == null ? 0 : templateData.hashCode())) * 31;
        Object obj = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        TemplateData templateData2 = this.LJII;
        int iHashCode4 = (iHashCode3 + (templateData2 == null ? 0 : templateData2.hashCode())) * 31;
        ComparableByteArray comparableByteArray = this.LJIIIIZZ;
        int iHashCode5 = (((((iHashCode4 + (comparableByteArray == null ? 0 : comparableByteArray.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        SSRHydrateConfig sSRHydrateConfig = this.LJIIJJI;
        int iHashCode6 = (((((iHashCode5 + (sSRHydrateConfig == null ? 0 : sSRHydrateConfig.hashCode())) * 31) + this.LJIIL.hashCode()) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31;
        CompactConfig compactConfig = this.LJIILJJIL;
        return iHashCode6 + (compactConfig != null ? compactConfig.hashCode() : 0);
    }

    public final String toString() {
        return "AnnieXLynxModel(url=" + this.LIZ + ", originalUri=" + this.LIZIZ + ", bid=" + this.LIZJ + ", globalProps=" + this.LIZLLL + ", extra=" + this.LJ + ", lynxViewBuilderParams=" + this.LJFF + ", sessionId=" + this.LJI + ", templateData=" + this.LJII + ", template=" + this.LJIIIIZZ + ", isSSR=" + this.LJIIIZ + ", isCompactMode=" + this.LJIIJ + ", ssrHydrateConfig=" + this.LJIIJJI + ", enterFrom=" + this.LJIIL + ", useXBridge3=" + this.LJIILIIL + ", compactConfig=" + this.LJIILJJIL + ')';
    }

    public final TemplateData getGlobalProps() {
        return this.LIZLLL;
    }

    public final LynxViewBuilderParams getLynxViewBuilderParams() {
        return this.LJFF;
    }

    public final Uri getOriginalUri() {
        return this.LIZIZ;
    }

    public final String getSessionId() {
        return this.LJI;
    }

    public final TemplateData getTemplateData() {
        return this.LJII;
    }

    public final String getUrl() {
        return this.LIZ;
    }

    public final boolean isSSR() {
        return this.LJIIIZ;
    }

    /* loaded from: classes17.dex */
    public static final class ComparableByteArray {
        public final byte[] LIZ;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ComparableByteArray(templateJS=");
            sb.append(Arrays.toString(this.LIZ));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.LIZ);
        }

        public ComparableByteArray(byte[] templateJS) {
            Intrinsics.checkNotNullParameter(templateJS, "templateJS");
            this.LIZ = templateJS;
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(ComparableByteArray.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.anniex.model.AnnieXLynxModel.ComparableByteArray");
            return Arrays.equals(this.LIZ, ((ComparableByteArray) obj).LIZ);
        }
    }

    public static final class SSRHydrateConfig {
        public final ComparableByteArray LIZ;
        public final String LIZIZ;
        public final TemplateData LIZJ;

        /* JADX WARN: Multi-variable type inference failed */
        public SSRHydrateConfig() {
            this((String) null, (TemplateData) (0 == true ? 1 : 0), 7);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SSRHydrateConfig)) {
                return false;
            }
            SSRHydrateConfig sSRHydrateConfig = (SSRHydrateConfig) obj;
            return Intrinsics.areEqual(this.LIZ, sSRHydrateConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, sSRHydrateConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, sSRHydrateConfig.LIZJ);
        }

        public final int hashCode() {
            ComparableByteArray comparableByteArray = this.LIZ;
            int iHashCode = (comparableByteArray == null ? 0 : comparableByteArray.hashCode()) * 31;
            String str = this.LIZIZ;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            TemplateData templateData = this.LIZJ;
            return iHashCode2 + (templateData != null ? templateData.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SSRHydrateConfig(template=");
            sb.append(this.LIZ);
            sb.append(", baseUrl=");
            sb.append(this.LIZIZ);
            sb.append(", templateData=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public SSRHydrateConfig(ComparableByteArray comparableByteArray, String str, TemplateData templateData) {
            this.LIZ = comparableByteArray;
            this.LIZIZ = str;
            this.LIZJ = templateData;
        }

        public /* synthetic */ SSRHydrateConfig(String str, TemplateData templateData, int i) {
            this((ComparableByteArray) null, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : templateData);
        }
    }

    public static final class CompactConfig {
        public final boolean LIZ;
        public final boolean LIZIZ;
        public final boolean LIZJ;
        public final boolean LIZLLL;
        public final boolean LJ;
        public final String LJFF;
        public final boolean LJI;

        public CompactConfig() {
            this(false, null, NitaOptAB.OPEN_ALL);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CompactConfig)) {
                return false;
            }
            CompactConfig compactConfig = (CompactConfig) obj;
            return this.LIZ == compactConfig.LIZ && this.LIZIZ == compactConfig.LIZIZ && this.LIZJ == compactConfig.LIZJ && this.LIZLLL == compactConfig.LIZLLL && this.LJ == compactConfig.LJ && Intrinsics.areEqual(this.LJFF, compactConfig.LJFF) && this.LJI == compactConfig.LJI;
        }

        public final int hashCode() {
            int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
            String str = this.LJFF;
            return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJI ? 1231 : 1237);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CompactConfig(compactBridge=");
            sb.append(this.LIZ);
            sb.append(", compactCanvas=");
            sb.append(this.LIZIZ);
            sb.append(", compactMonitor=");
            sb.append(this.LIZJ);
            sb.append(", disableSignVerify=");
            sb.append(this.LIZLLL);
            sb.append(", enableBridgeDelayInit=");
            sb.append(this.LJ);
            sb.append(", monitorID=");
            sb.append(this.LJFF);
            sb.append(", trimGlobalProps=");
            sb.append(this.LJI);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public CompactConfig(boolean z, String str, int i) {
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            if ((i & 1) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i & 2) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i & 4) != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i & 8) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = (i & 16) != 0 ? false : z;
            str = (i & 32) != 0 ? null : str;
            boolean z6 = (i & 64) != 0;
            this.LIZ = z2;
            this.LIZIZ = z3;
            this.LIZJ = z4;
            this.LIZLLL = z5;
            this.LJ = z;
            this.LJFF = str;
            this.LJI = z6;
        }
    }

    public AnnieXLynxModel(String url, Uri originalUri, String bid, TemplateData templateData, Object obj, LynxViewBuilderParams lynxViewBuilderParams, String sessionId, TemplateData templateData2, ComparableByteArray comparableByteArray, boolean z, boolean z2, SSRHydrateConfig sSRHydrateConfig, String enterFrom, boolean z3, CompactConfig compactConfig) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(originalUri, "originalUri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(lynxViewBuilderParams, "lynxViewBuilderParams");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = url;
        this.LIZIZ = originalUri;
        this.LIZJ = bid;
        this.LIZLLL = templateData;
        this.LJ = obj;
        this.LJFF = lynxViewBuilderParams;
        this.LJI = sessionId;
        this.LJII = templateData2;
        this.LJIIIIZZ = comparableByteArray;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = sSRHydrateConfig;
        this.LJIIL = enterFrom;
        this.LJIILIIL = z3;
        this.LJIILJJIL = compactConfig;
        this.LJIILLIIL = "";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnnieXLynxModel(String str, Uri uri, String str2, TemplateData templateData, Object obj, LynxViewBuilderParams lynxViewBuilderParams, String str3, TemplateData templateData2, ComparableByteArray comparableByteArray, boolean z, boolean z2, SSRHydrateConfig sSRHydrateConfig, String str4, CompactConfig compactConfig, int i) {
        boolean z3;
        SSRHydrateConfig sSRHydrateConfig2 = sSRHydrateConfig;
        String str5 = str4;
        boolean z4 = z2;
        boolean z5 = z;
        TemplateData templateData3 = templateData2;
        Object obj2 = obj;
        ComparableByteArray comparableByteArray2 = comparableByteArray;
        TemplateData templateData4 = templateData;
        String str6 = (i & 4) != 0 ? "default_bid" : str2;
        templateData4 = (i & 8) != 0 ? null : templateData4;
        obj2 = (i & 16) != 0 ? null : obj2;
        templateData3 = (i & 128) != 0 ? null : templateData3;
        comparableByteArray2 = (i & 256) != 0 ? null : comparableByteArray2;
        z5 = (i & 512) != 0 ? false : z5;
        z4 = (i & 1024) != 0 ? false : z4;
        sSRHydrateConfig2 = (i & 2048) != 0 ? null : sSRHydrateConfig2;
        str5 = (i & 4096) != 0 ? "annieXCard" : str5;
        if ((i & 8192) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this(str, uri, str6, templateData4, obj2, lynxViewBuilderParams, str3, templateData3, comparableByteArray2, z5, z4, sSRHydrateConfig2, str5, z3, (i & 16384) == 0 ? compactConfig : null);
    }

    public static AnnieXLynxModel copy$default(AnnieXLynxModel annieXLynxModel, String str, Uri uri, String str2, TemplateData templateData, Object obj, LynxViewBuilderParams lynxViewBuilderParams, String str3, TemplateData templateData2, ComparableByteArray comparableByteArray, boolean z, boolean z2, SSRHydrateConfig sSRHydrateConfig, String str4, boolean z3, CompactConfig compactConfig, int i, Object obj2) {
        CompactConfig compactConfig2 = compactConfig;
        boolean z4 = z3;
        String enterFrom = str4;
        SSRHydrateConfig sSRHydrateConfig2 = sSRHydrateConfig;
        boolean z5 = z2;
        boolean z6 = z;
        ComparableByteArray comparableByteArray2 = comparableByteArray;
        TemplateData templateData3 = templateData2;
        String sessionId = str3;
        LynxViewBuilderParams lynxViewBuilderParams2 = lynxViewBuilderParams;
        Object obj3 = obj;
        TemplateData templateData4 = templateData;
        String bid = str2;
        Uri originalUri = uri;
        String url = str;
        if ((i & 1) != 0) {
            url = annieXLynxModel.LIZ;
        }
        if ((i & 2) != 0) {
            originalUri = annieXLynxModel.LIZIZ;
        }
        if ((i & 4) != 0) {
            bid = annieXLynxModel.LIZJ;
        }
        if ((i & 8) != 0) {
            templateData4 = annieXLynxModel.LIZLLL;
        }
        if ((i & 16) != 0) {
            obj3 = annieXLynxModel.LJ;
        }
        if ((i & 32) != 0) {
            lynxViewBuilderParams2 = annieXLynxModel.LJFF;
        }
        if ((i & 64) != 0) {
            sessionId = annieXLynxModel.LJI;
        }
        if ((i & 128) != 0) {
            templateData3 = annieXLynxModel.LJII;
        }
        if ((i & 256) != 0) {
            comparableByteArray2 = annieXLynxModel.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            z6 = annieXLynxModel.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            z5 = annieXLynxModel.LJIIJ;
        }
        if ((i & 2048) != 0) {
            sSRHydrateConfig2 = annieXLynxModel.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            enterFrom = annieXLynxModel.LJIIL;
        }
        if ((i & 8192) != 0) {
            z4 = annieXLynxModel.LJIILIIL;
        }
        if ((i & 16384) != 0) {
            compactConfig2 = annieXLynxModel.LJIILJJIL;
        }
        annieXLynxModel.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(originalUri, "originalUri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(lynxViewBuilderParams2, "lynxViewBuilderParams");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Object obj4 = obj3;
        return new AnnieXLynxModel(url, originalUri, bid, templateData4, obj4, lynxViewBuilderParams2, sessionId, templateData3, comparableByteArray2, z6, z5, sSRHydrateConfig2, enterFrom, z4, compactConfig2);
    }
}
