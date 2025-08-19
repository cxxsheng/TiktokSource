package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import com.bytedance.ies.ugc.aweme.book.service.BookServiceDouyinImpl;
import com.bytedance.ies.ugc.aweme.book_api.IBookService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031890cqm implements IBookService {
    public static final C1031890cqm LIZIZ = new C1031890cqm();
    public final /* synthetic */ IBookService LIZ;

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final Object createBookAnchor(Object obj, ViewGroup parent, String eventType, Activity activity) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.createBookAnchor(obj, parent, eventType, activity);
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void createBoolPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.LIZ.createBoolPublishExtension(extensions);
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void openBookCommentInput(Context context, C10EG commentParams, Function0<Unit> successCallback) {
        Intrinsics.checkNotNullParameter(commentParams, "commentParams");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        this.LIZ.openBookCommentInput(context, commentParams, successCallback);
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final boolean openBookDetail(Context context, String str, Aweme aweme, String str2, boolean z, Function1<? super Boolean, Unit> function1) {
        return this.LIZ.openBookDetail(context, str, aweme, str2, z, function1);
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final boolean openBookDetail(Context context, String str, String str2, boolean z) {
        return this.LIZ.openBookDetail(context, str, "scan_qr_code", true);
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void openBookDetailVideo(Context context, Aweme aweme, String schema, String str) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ.openBookDetailVideo(context, aweme, schema, str);
    }

    public C1031890cqm() {
        IBookService iBookServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBookService.class, false);
        if (serviceFromMap != null) {
            iBookServiceLIZ = (IBookService) serviceFromMap;
        } else {
            iBookServiceLIZ = BookServiceDouyinImpl.LIZ();
        }
        this.LIZ = iBookServiceLIZ;
    }
}
