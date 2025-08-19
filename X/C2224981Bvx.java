package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.1Bvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224981Bvx {
    public static final /* synthetic */ int LIZ = 0;

    public static BaseResult LIZ(BdpAppContext bdpAppContext, File file, byte[] bArr, boolean z) throws IOException {
        long length;
        FileService fileService = (FileService) bdpAppContext.getService(FileService.class);
        if (z) {
            length = bArr.length;
        } else if (file.length() <= bArr.length) {
            length = bArr.length - file.length();
        } else {
            length = 0;
        }
        if (length != 0 && !fileService.allocUserDirSpace(length)) {
            return new BaseResult(ResultType.OVER_SIZE);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file.getAbsolutePath(), z);
        DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
        dataOutputStream.write(bArr, 0, bArr.length);
        dataOutputStream.close();
        fileOutputStream.close();
        return new BaseResult(ResultType.SUCCESS);
    }
}
