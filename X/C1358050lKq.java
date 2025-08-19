package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerInstances;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerRepository;
import com.ss.android.ugc.tools.infosticker.repository.internal.ILegacyInfoStickerInstancesKt;

/* renamed from: X.0lKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358050lKq extends ViewModelProvider.NewInstanceFactory {
    public static volatile C1358050lKq b;
    public final InfoStickerRepository a;

    public C1358050lKq(InfoStickerRepository infoStickerRepository) {
        this.a = infoStickerRepository;
    }

    public static C1358050lKq LIZ(Application application) {
        if (b == null) {
            synchronized (C1358050lKq.class) {
                b = new C1358050lKq(new InfoStickerRepository(application.getApplicationContext()));
            }
        }
        return b;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) {
        if (cls.isAssignableFrom(C1354650lFM.class)) {
            return new C1354650lFM(this.a, (InterfaceC413530G3g) ILegacyInfoStickerInstancesKt.LIZ.getValue(), (InterfaceC1354390lEw) InfoStickerInstances.LIZIZ.getValue(), (InterfaceC1354150lEY) InfoStickerInstances.LJFF.getValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknow ViewModel class: ");
        sb.append(cls.getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
