package X;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import java.util.List;

/* renamed from: X.14sJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20443614sJ {
    int LIZIZ();

    List<ShareMergeMsgDbModel> LJ(long j, String str, List<Long> list);

    boolean LJJJIL(Message message, long j);

    String getCreator();

    TableSchema getTableSchema();

    boolean insertOrUpdate(ShareMergeMsgDbModel shareMergeMsgDbModel);
}
