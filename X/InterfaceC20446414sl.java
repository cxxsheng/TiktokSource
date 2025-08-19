package X;

import com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl;

/* renamed from: X.14sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20446414sl {
    CursorImpl LIZ(String str);

    void endTransaction();

    void execSQL(String str);

    String getDatabaseName();

    Integer getVersion();

    Boolean inTransaction();

    boolean isOpen();

    void setTransactionSuccessful();
}
