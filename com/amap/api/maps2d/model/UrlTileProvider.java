package com.amap.api.maps2d.model;

import com.amap.api.mapcore2d.ck;
import com.amap.api.mapcore2d.cm;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

/* loaded from: classes41.dex */
public abstract class UrlTileProvider implements TileProvider {
    public final int a;
    public final int b;

    public abstract URL getTileUrl(int i, int i2, int i3);

    @Override // com.amap.api.maps2d.model.TileProvider
    public int getTileHeight() {
        return this.b;
    }

    @Override // com.amap.api.maps2d.model.TileProvider
    public int getTileWidth() {
        return this.a;
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public UrlTileProvider(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += i;
        }
    }

    @Override // com.amap.api.maps2d.model.TileProvider
    public final Tile getTile(int i, int i2, int i3) {
        URL tileUrl = getTileUrl(i, i2, i3);
        if (tileUrl == null) {
            return TileProvider.NO_TILE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url: ");
        sb.append(tileUrl.toString());
        ck.a("UrlTileProvider", StringBuilderCache.release(sb), 111);
        try {
            return new Tile(this.a, this.b, a(tileUrl.openStream()));
        } catch (IOException e) {
            cm.a(e, "UrlTileProvider", "getTile");
            return TileProvider.NO_TILE;
        }
    }
}
