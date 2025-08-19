package X;

import java.io.File;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "抖音-相机-存储治理专项", replaceWith = @ReplaceWith(expression = "CTFileProvider", imports = {}))
/* renamed from: X.0zS2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1900670zS2 {
    @Deprecated(message = "新增目录按规范替换", replaceWith = @ReplaceWith(expression = "creationTempDir", imports = {}))
    String LIZ();

    void LIZIZ(String str);

    String LIZJ(String str);

    File LIZLLL(File file, String str);

    String LJ(String str);

    @Deprecated(message = "新增目录按规范替换", replaceWith = @ReplaceWith(expression = "creationTempDir", imports = {}))
    String LJFF(String str);

    @Deprecated(message = "新增目录按规范替换", replaceWith = @ReplaceWith(expression = "creationTempDir", imports = {}))
    String LJI(String str);

    String LJII(String str);

    File getFile(String str);
}
