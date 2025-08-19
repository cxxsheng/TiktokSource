package X;

import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;

/* renamed from: X.0roJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1606960roJ implements DataSubscriber<Boolean> {
    public abstract void LIZ(DataSource<Boolean> dataSource);

    public abstract void LIZIZ(boolean z);

    @Override // com.facebook.datasource.DataSubscriber
    public final void onCancellation(DataSource<Boolean> dataSource) {
    }

    @Override // com.facebook.datasource.DataSubscriber
    public final void onProgressUpdate(DataSource<Boolean> dataSource) {
    }

    @Override // com.facebook.datasource.DataSubscriber
    public final void onFailure(DataSource<Boolean> dataSource) {
        try {
            LIZ(dataSource);
        } finally {
            dataSource.close();
        }
    }

    @Override // com.facebook.datasource.DataSubscriber
    public final void onNewResult(DataSource<Boolean> dataSource) {
        try {
            LIZIZ(dataSource.getResult().booleanValue());
        } finally {
            dataSource.close();
        }
    }
}
