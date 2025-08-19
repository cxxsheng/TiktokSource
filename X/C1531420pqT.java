package X;

import com.bytedance.env.api.AccessKeyType;
import com.bytedance.env.api.GeckoConfig;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.model.ResourceLoaderType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0pqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531420pqT {
    public static List LIZ() {
        AccessKeyType accessKeyType;
        int i;
        ResourceLoaderType resourceLoaderType;
        GeckoConfig geckoConfigLIZ = C1223200hpL.LIZ();
        if (geckoConfigLIZ != null) {
            accessKeyType = geckoConfigLIZ.getAccessKeyType();
        } else {
            accessKeyType = null;
        }
        if (accessKeyType == null) {
            i = -1;
        } else {
            i = C1531430pqU.LIZIZ[accessKeyType.ordinal()];
        }
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"5fb33cde3ebff01c8433ddc22aac0816", "c03e7f8feccb52c8e0f55f63b8025d0f", "6e5ea4687a1ae236f7677bed242a0bdd", "c772b372d999d01c25c1255e4d92ccad", "d8feacce0eae150c8140e5c435ccbbda"});
                }
                return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"68f927652a5370ec9f4ae1dbaf56fd85", "07467e91f0656ae9451e9beef41d1d87", "92549089bbfda222da88c565422ff344", "feb359d0564d243c06dbcf0c0446d372", "afe58e0f6709cd80a6524f309678f67d"});
            }
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"36723dc3e85a23e701d1697d57de07ed", "0e99390a97a5105f755f73fe564a63ad", "5436709938b15832912cf5322009c03d", "46c563b112f40133a95aa5596d83790b", "e1927d8fdbbf6786914e8ca27307104b"});
        }
        C1531300pqH resourceLoaderEnvData = ResourceLoader.INSTANCE.getResourceLoaderEnvData();
        if (resourceLoaderEnvData != null && (resourceLoaderType = resourceLoaderEnvData.LIZ) != null) {
            int i2 = C1531430pqU.LIZ[resourceLoaderType.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"68f927652a5370ec9f4ae1dbaf56fd85", "07467e91f0656ae9451e9beef41d1d87", "92549089bbfda222da88c565422ff344", "feb359d0564d243c06dbcf0c0446d372", "afe58e0f6709cd80a6524f309678f67d"});
                }
            } else {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"36723dc3e85a23e701d1697d57de07ed", "0e99390a97a5105f755f73fe564a63ad", "5436709938b15832912cf5322009c03d", "46c563b112f40133a95aa5596d83790b", "e1927d8fdbbf6786914e8ca27307104b"});
            }
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"5fb33cde3ebff01c8433ddc22aac0816", "c03e7f8feccb52c8e0f55f63b8025d0f", "6e5ea4687a1ae236f7677bed242a0bdd", "c772b372d999d01c25c1255e4d92ccad", "d8feacce0eae150c8140e5c435ccbbda"});
    }
}
