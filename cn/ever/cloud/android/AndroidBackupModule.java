package cn.ever.cloud.android;

import cn.ever.cloud.android.services.upload.MediaUploadCompleter;
import cn.ever.cloud.android.services.upload.UploadGuard;
import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes6.dex */
public abstract class AndroidBackupModule {
    public static final Companion Companion = new Companion();

    public abstract MediaUploadCompleter bindUploadCompleter(MediaUploadCompleterImpl mediaUploadCompleterImpl);

    @Module
    public static final class Companion {
        @Provides
        public final UploadGuard provideUploadGuard() {
            return new UploadGuard();
        }
    }
}
