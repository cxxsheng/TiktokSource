package cn.ever.cloud.android.entity;

import cn.ever.cloud.utils.error.ClientError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class AssetIdUtil {
    public static final AssetIdUtil INSTANCE = new AssetIdUtil();

    public static final class AssetId {
        public final long id;
        public final AssetIdType idType;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.id), this.idType};
        }

        public final AssetId copy(long j, AssetIdType idType) {
            Intrinsics.checkNotNullParameter(idType, "idType");
            return new AssetId(j, idType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AssetId) {
                return CheckNpe.checkEqual(((AssetId) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AssetIdUtil$AssetId:%s,%s", getObjects());
        }

        public final long getId() {
            return this.id;
        }

        public final AssetIdType getIdType() {
            return this.idType;
        }

        public AssetId(long j, AssetIdType idType) {
            Intrinsics.checkNotNullParameter(idType, "idType");
            this.id = j;
            this.idType = idType;
        }
    }

    public enum AssetIdType {
        LOCAL_ID(0),
        CLOUD_ID(1),
        LINK_ID(2);

        public final int type;

        public final int getType() {
            return this.type;
        }

        AssetIdType(int i) {
            this.type = i;
        }
    }

    private final List<String> split(String str) {
        return StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
    }

    public final AssetId parseAssetId(String str) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(str, "str");
        List<String> listSplit = split(str);
        if (listSplit.size() >= 2) {
            int i = Integer.parseInt(listSplit.get(0));
            AssetIdType assetIdType = AssetIdType.LOCAL_ID;
            if (i != assetIdType.getType()) {
                assetIdType = AssetIdType.CLOUD_ID;
                if (i != assetIdType.getType()) {
                    assetIdType = AssetIdType.LINK_ID;
                    if (i != assetIdType.getType()) {
                        ClientError.Companion companion = ClientError.Companion;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parse assetId:");
                        sb.append(str);
                        sb.append(", invalid type:");
                        sb.append(i);
                        throw companion.internal(StringBuilderCache.release(sb));
                    }
                }
            }
            return new AssetId(Long.parseLong(listSplit.get(1)), assetIdType);
        }
        ClientError.Companion companion2 = ClientError.Companion;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parse assetId empty:");
        sb2.append(str);
        throw companion2.internal(StringBuilderCache.release(sb2));
    }

    public final String idToString(long j, AssetIdType assetIdType) {
        Intrinsics.checkNotNullParameter(assetIdType, "assetIdType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(assetIdType.getType());
        sb.append('_');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    public final long parseAssetId(String str, AssetIdType assetIdType) {
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(assetIdType, "assetIdType");
        List<String> listSplit = split(str);
        if (listSplit.size() >= 2) {
            if (Integer.parseInt(listSplit.get(0)) == assetIdType.getType()) {
                return Long.parseLong(listSplit.get(1));
            }
            ClientError.Companion companion = ClientError.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse assetId:");
            sb.append(str);
            sb.append(", invalid type:");
            sb.append(assetIdType);
            throw companion.internal(StringBuilderCache.release(sb));
        }
        ClientError.Companion companion2 = ClientError.Companion;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parse assetId empty:");
        sb2.append(str);
        throw companion2.internal(StringBuilderCache.release(sb2));
    }
}
